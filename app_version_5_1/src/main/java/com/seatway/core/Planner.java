package com.seatway.core;

import com.seatway.core.Api.ConnectionDto;
import com.seatway.core.Api.LegDto;
import com.seatway.core.Api.PlaceDto;
import com.seatway.core.Api.ReservationRequest;
import com.seatway.core.Api.StopOptionDto;
import com.seatway.core.Timetable.Place;
import com.seatway.core.Timetable.Run;
import com.seatway.core.Timetable.Station;
import com.seatway.core.Timetable.StopTime;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * The booking and discovery rules of Seatway.
 *
 * <ul>
 *   <li>Connections: every train that calls at the origin and later at the destination.</li>
 *   <li>Discovery stops (QFD H1): places at stations between origin and destination.</li>
 *   <li>Safe-time buffer (QFD H2): a place is only suggested if the visit, the walk there and back
 *       and a 30-minute margin all fit before a later train continues to the destination.</li>
 *   <li>Senior price: 30% off for travellers aged 60+ (sample rule).</li>
 *   <li>Journeys with changes (version 5): when two stations are not on the same line, the journey is found with
 *       one or two changes, each with at least {@value #MIN_CHANGE_MINUTES} minutes to change trains and at most
 *       {@value #MAX_WAIT_MINUTES} minutes of waiting. Every pair of stations works in both directions.</li>
 * </ul>
 */
public class Planner {

    public static final int SAFETY_MARGIN_MINUTES = 30;
    public static final int MAX_SUGGESTIONS = 3;
    public static final BigDecimal SENIOR_FACTOR = new BigDecimal("0.70");
    /** Time to change trains: enough for an older traveller to find the platform calmly. */
    public static final int MIN_CHANGE_MINUTES = 15;
    /** Longer waits are not offered as a change (the traveller would rather take a later train). */
    public static final int MAX_WAIT_MINUTES = 180;
    public static final int MAX_CHANGES = 2;
    private static final DateTimeFormatter HM = DateTimeFormatter.ofPattern("HH:mm");

    /** Tells the planner how many seats are already booked on a run on a given day. */
    public interface SeatCounter {
        int used(long runId, LocalDate date);
    }

    /** Tells the planner which seats ("carriage-number", e.g. "2-13") are taken on a run on a given day (5.1). */
    public interface TakenSeats {
        java.util.Set<String> taken(long runId, LocalDate date);
    }

    public static final TakenSeats NO_SEATS_TAKEN = (runId, date) -> java.util.Set.of();
    public static final int SEATS_PER_CARRIAGE = 20;
    public static final int SEATS_PER_ROW = 4;
    /** Seat preferences the traveller can choose (version 5.1). */
    public static final List<String> SEAT_PREFS = List.of("WINDOW", "AISLE", "DOOR", "TOILET", "QUIET");

    /** A rule was broken; the message is shown to the traveller in their language. */
    public static class PlanException extends RuntimeException {
        private final Msg msg;
        private final Object[] args;
        private final String field;
        private final int status;

        public PlanException(Msg msg, String field, int status, Object... args) {
            super(msg.text(Msg.Lang.PL, args));
            this.msg = msg;
            this.args = args;
            this.field = field;
            this.status = status;
        }

        /** The message in "pl" or "en". */
        public String message(String lang) {
            return msg.text(lang, args);
        }

        public Msg msg() {
            return msg;
        }

        public String field() {
            return field;
        }

        public int status() {
            return status;
        }
    }

    /** A checked, priced reservation ready to be saved. */
    public record Plan(LocalDate date, boolean senior, String fromId, String toId,
                       String passengerName, String bookingFor, String contact,
                       Place place, Integer minutesAtStop, List<LegDto> legs, BigDecimal total) {
    }

    private final Map<String, Station> stations;
    private final List<Run> runs;
    private final Map<Long, Place> places;

    public Planner(List<Station> stations, List<Run> runs, List<Place> places) {
        this.stations = stations.stream().collect(Collectors.toMap(Station::id, Function.identity()));
        this.runs = List.copyOf(runs);
        this.places = places.stream().collect(Collectors.toMap(Place::id, Function.identity()));
    }

    // ------------------------------------------------------------------ queries

    public List<Station> stations() {
        return stations.values().stream().sorted(Comparator.comparing(Station::name)).toList();
    }

    public String stationName(String id) {
        Station s = stations.get(id);
        return s == null ? id : s.name();
    }

    public List<ConnectionDto> connections(String from, String to, String dateText, boolean senior,
                                           SeatCounter seats, LocalDateTime now) {
        checkStations(from, to);
        LocalDate date = parseDate(dateText, now);
        LocalTime earliest = date.equals(now.toLocalDate()) ? now.toLocalTime().plusMinutes(5) : LocalTime.MIN;
        List<ConnectionDto> result = new ArrayList<>();
        for (List<Segment> journey : journeys(from, to, earliest)) {
            result.add(toConnection(journey, from, to, date, senior, seats));
        }
        result.sort(Comparator.comparing(ConnectionDto::departure).thenComparing(ConnectionDto::arrival)
                .thenComparingInt(ConnectionDto::changes));
        return result;
    }

    /** One train of a journey: the run and the part of it the traveller uses. */
    record Segment(Run run, String from, String to) {
        LocalTime departure() {
            return run.stopAt(from).departure();
        }

        LocalTime arrival() {
            return run.stopAt(to).arrival();
        }
    }

    /**
     * All sensible journeys from "from" to "to" leaving at or after "earliest": direct trains and trips with up to
     * two changes. A journey is left out when another one leaves no earlier, arrives no later and has no more changes.
     */
    List<List<Segment>> journeys(String from, String to, LocalTime earliest) {
        List<List<Segment>> found = new ArrayList<>();
        search(from, to, earliest, new ArrayList<>(), new java.util.HashSet<>(List.of(from)), found);
        List<List<Segment>> kept = new ArrayList<>();
        for (List<Segment> j : found) {
            boolean dominated = false;
            for (List<Segment> k : found) {
                if (k == j) {
                    continue;
                }
                boolean noWorse = !dep(k).isBefore(dep(j)) && !arr(k).isAfter(arr(j)) && k.size() <= j.size();
                boolean better = dep(k).isAfter(dep(j)) || arr(k).isBefore(arr(j)) || k.size() < j.size();
                if (noWorse && (better || found.indexOf(k) < found.indexOf(j))) {
                    dominated = true;
                    break;
                }
            }
            if (!dominated) {
                kept.add(j);
            }
        }
        return kept;
    }

    private void search(String at, String to, LocalTime notBefore, List<Segment> path, java.util.Set<String> visited,
                        List<List<Segment>> found) {
        for (Run run : runs) {
            StopTime board = run.stopAt(at);
            if (board == null || board.departure() == null || board.departure().isBefore(notBefore)) {
                continue;
            }
            if (!path.isEmpty()) {
                Segment last = path.get(path.size() - 1);
                if (last.run().id() == run.id()
                        || minutes(last.arrival(), board.departure()) > MAX_WAIT_MINUTES) {
                    continue;
                }
            }
            for (StopTime s : run.stops()) {
                if (s.seq() <= board.seq() || s.arrival() == null || visited.contains(s.stationId())) {
                    continue;
                }
                Segment seg = new Segment(run, at, s.stationId());
                path.add(seg);
                if (s.stationId().equals(to)) {
                    found.add(List.copyOf(path));
                } else if (path.size() <= MAX_CHANGES) {
                    visited.add(s.stationId());
                    search(s.stationId(), to, s.arrival().plusMinutes(MIN_CHANGE_MINUTES), path, visited, found);
                    visited.remove(s.stationId());
                }
                path.remove(path.size() - 1);
            }
        }
    }

    private static LocalTime dep(List<Segment> j) {
        return j.get(0).departure();
    }

    private static LocalTime arr(List<Segment> j) {
        return j.get(j.size() - 1).arrival();
    }

    private ConnectionDto toConnection(List<Segment> journey, String from, String to, LocalDate date, boolean senior,
                                       SeatCounter seats) {
        List<LegDto> legs = new ArrayList<>();
        List<String> via = new ArrayList<>();
        int left = Integer.MAX_VALUE;
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < journey.size(); i++) {
            Segment seg = journey.get(i);
            LegDto leg = leg(i + 1, seg.run(), seg.from(), seg.to(), senior);
            legs.add(leg);
            total = total.add(leg.price());
            left = Math.min(left, seg.run().capacity() - seats.used(seg.run().id(), date));
            int a = seg.run().stopAt(seg.from()).seq();
            int b = seg.run().stopAt(seg.to()).seq();
            for (StopTime s : seg.run().stops()) {
                if (s.seq() > a && s.seq() < b) {
                    via.add(stationName(s.stationId()));
                }
            }
            if (i < journey.size() - 1) {
                via.add(stationName(seg.to()));
            }
        }
        Segment first = journey.get(0);
        Segment last = journey.get(journey.size() - 1);
        boolean direct = journey.size() == 1;
        boolean stopPossible = direct
                && !stopOptions(first.run(), from, to, date, senior, seats, Msg.Lang.PL).isEmpty();
        String runName = journey.stream().map(s -> s.run().name()).collect(Collectors.joining(" + "));
        return new ConnectionDto(first.run().id(), runName, from, stationName(from), to, stationName(to),
                first.departure().format(HM), last.arrival().format(HM), minutes(first.departure(), last.arrival()),
                first.run().stopAt(from).platform(), money(total), senior, Math.max(left, 0), stopPossible,
                List.copyOf(via), journey.size() - 1, List.copyOf(legs));
    }

    public List<StopOptionDto> stops(long runId, String from, String to, String dateText, boolean senior,
                                     SeatCounter seats, LocalDateTime now) {
        return stops(runId, from, to, dateText, senior, seats, now, Msg.Lang.PL);
    }

    /** Possible stops on the way, with the place texts in the given language ("pl" or "en"). */
    public List<StopOptionDto> stops(long runId, String from, String to, String dateText, boolean senior,
                                     SeatCounter seats, LocalDateTime now, String lang) {
        checkStations(from, to);
        LocalDate date = parseDate(dateText, now);
        Run run = run(runId);
        if (!run.serves(from, to)) {
            throw new PlanException(Msg.ROUTE_NOT_SERVED, "runId", 400);
        }
        return stopOptions(run, from, to, date, senior, seats, lang);
    }

    public PlaceDto place(long id) {
        return place(id, Msg.Lang.PL);
    }

    /** Place details with the texts in the given language ("pl" or "en"). */
    public PlaceDto place(long id, String lang) {
        Place p = places.get(id);
        if (p == null) {
            throw new PlanException(Msg.PLACE_NOT_FOUND, "placeId", 404);
        }
        return toDto(p, lang);
    }

    // ------------------------------------------------------------------ reservation

    /** Checks every rule again on the server; prices and times from the browser are never trusted. */
    public Plan plan(ReservationRequest r, SeatCounter seats, LocalDateTime now) {
        return plan(r, seats, NO_SEATS_TAKEN, now);
    }

    /** Like {@link #plan(ReservationRequest, SeatCounter, LocalDateTime)}, and gives every train a free seat. */
    public Plan plan(ReservationRequest r, SeatCounter seats, TakenSeats taken, LocalDateTime now) {
        return withSeats(planTrip(r, seats, now), r, taken);
    }

    private Plan planTrip(ReservationRequest r, SeatCounter seats, LocalDateTime now) {
        if (r == null) {
            throw new PlanException(Msg.NO_DATA, null, 400);
        }
        String name = r.passengerName() == null ? "" : r.passengerName().trim().replaceAll("\\s+", " ");
        if (name.isEmpty()) {
            throw new PlanException(Msg.NAME_REQUIRED,
                    "passengerName", 400);
        }
        if (name.length() < 2 || name.length() > 80) {
            throw new PlanException(Msg.NAME_LENGTH, "passengerName", 400);
        }
        if (!looksLikeName(name)) {
            throw new PlanException(Msg.NAME_LETTERS, "passengerName", 400);
        }
        String bookingFor = "OTHER".equals(r.bookingFor()) ? "OTHER" : "SELF";
        String contact = r.contact() == null ? null : r.contact().trim();
        if (contact != null && contact.isEmpty()) {
            contact = null;
        }
        if (contact != null && contact.length() > 100) {
            throw new PlanException(Msg.CONTACT_LENGTH, "contact", 400);
        }
        if (r.runId() == null) {
            throw new PlanException(Msg.RUN_REQUIRED, "runId", 400);
        }
        checkStations(r.from(), r.to());
        LocalDate date = parseDate(r.date(), now);
        boolean senior = Boolean.TRUE.equals(r.senior());

        Run first = run(r.runId());
        if (r.changes() != null && !r.changes().isEmpty()) {
            return planWithChanges(r, first, date, senior, name, bookingFor, contact, seats, now);
        }
        if (!first.serves(r.from(), r.to())) {
            throw new PlanException(Msg.ROUTE_NOT_SERVED, "runId", 400);
        }
        if (date.equals(now.toLocalDate()) && first.stopAt(r.from()).departure().isBefore(now.toLocalTime())) {
            throw new PlanException(Msg.DEPARTED, "runId", 409);
        }

        List<LegDto> legs = new ArrayList<>();
        Place place = null;
        Integer minutesAtStop = null;

        if (r.placeId() == null) {
            requireSeat(first, date, seats);
            legs.add(leg(1, first, r.from(), r.to(), senior));
        } else {
            place = places.get(r.placeId());
            if (place == null) {
                throw new PlanException(Msg.PLACE_NOT_FOUND, "placeId", 404);
            }
            String stop = place.stationId();
            StopTime atStop = first.stopAt(stop);
            if (atStop == null || atStop.seq() <= first.stopAt(r.from()).seq()
                    || atStop.seq() >= first.stopAt(r.to()).seq()) {
                throw new PlanException(Msg.PLACE_NOT_ON_ROUTE, "placeId", 400);
            }
            if (r.nextRunId() == null) {
                throw new PlanException(Msg.NEXT_RUN_REQUIRED, "nextRunId", 400);
            }
            Run next = run(r.nextRunId());
            if (!next.serves(stop, r.to())) {
                throw new PlanException(Msg.NEXT_RUN_WRONG, "nextRunId", 400);
            }
            LocalTime arrive = atStop.arrival();
            LocalTime leave = next.stopAt(stop).departure();
            int available = minutes(arrive, leave);
            if (available < requiredMinutes(place)) {
                throw new PlanException(Msg.NOT_ENOUGH_TIME,
                        "nextRunId", 400);
            }
            requireSeat(first, date, seats);
            requireSeat(next, date, seats);
            legs.add(leg(1, first, r.from(), stop, senior));
            legs.add(leg(2, next, stop, r.to(), senior));
            minutesAtStop = available;
        }
        BigDecimal total = legs.stream().map(LegDto::price).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Plan(date, senior, r.from(), r.to(), name, bookingFor, contact, place, minutesAtStop,
                List.copyOf(legs), money(total));
    }

    /**
     * A journey with changes: every train must run between its stations, and each change must leave at least
     * {@value #MIN_CHANGE_MINUTES} minutes. A stop on the way is only offered on direct journeys.
     */
    private Plan planWithChanges(ReservationRequest r, Run first, LocalDate date, boolean senior, String name,
                                 String bookingFor, String contact, SeatCounter seats, LocalDateTime now) {
        if (r.placeId() != null) {
            throw new PlanException(Msg.STOP_ONLY_DIRECT, "placeId", 400);
        }
        if (r.changes().size() > MAX_CHANGES) {
            throw new PlanException(Msg.TOO_MANY_CHANGES, "changes", 400);
        }
        List<String> points = new ArrayList<>();
        List<Run> trains = new ArrayList<>();
        points.add(r.from());
        trains.add(first);
        for (Api.ChangeDto c : r.changes()) {
            if (c == null || c.stationId() == null || !stations.containsKey(c.stationId()) || c.runId() == null) {
                throw new PlanException(Msg.CHANGE_WRONG, "changes", 400);
            }
            points.add(c.stationId());
            trains.add(run(c.runId()));
        }
        points.add(r.to());
        List<LegDto> legs = new ArrayList<>();
        for (int i = 0; i < trains.size(); i++) {
            Run train = trains.get(i);
            String a = points.get(i);
            String b = points.get(i + 1);
            if (!train.serves(a, b)) {
                throw new PlanException(i == 0 ? Msg.ROUTE_NOT_SERVED : Msg.CHANGE_WRONG, i == 0 ? "runId" : "changes", 400);
            }
            if (i == 0 && date.equals(now.toLocalDate()) && train.stopAt(a).departure().isBefore(now.toLocalTime())) {
                throw new PlanException(Msg.DEPARTED, "runId", 409);
            }
            if (i > 0) {
                LocalTime arrived = trains.get(i - 1).stopAt(a).arrival();
                LocalTime leaves = train.stopAt(a).departure();
                if (minutes(arrived, leaves) < MIN_CHANGE_MINUTES) {
                    throw new PlanException(Msg.CHANGE_TOO_SHORT, "changes", 409, stationName(a));
                }
            }
            requireSeat(train, date, seats);
            legs.add(leg(i + 1, train, a, b, senior));
        }
        BigDecimal total = legs.stream().map(LegDto::price).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Plan(date, senior, r.from(), r.to(), name, bookingFor, contact, null, null,
                List.copyOf(legs), money(total));
    }

    /**
     * A name must be written in letters: it may contain spaces, hyphens, apostrophes and dots
     * (e.g. "Anna Nowak-Kowalska", "O'Neil", "J. Kowalski"), but no digits or other symbols,
     * and it needs at least two letters. "123" or "@@@" are refused.
     */
    public static boolean looksLikeName(String name) {
        if (name == null || !name.matches("[\\p{L}][\\p{L} .'\u2019-]*")) {
            return false;
        }
        return name.codePoints().filter(Character::isLetter).count() >= 2;
    }

    public Plan withoutStop(Plan original, long firstRunId) {
        LegDto leg = directLeg(firstRunId, original.fromId(), original.toId(), original.senior());
        return new Plan(original.date(), original.senior(), original.fromId(), original.toId(),
                original.passengerName(), original.bookingFor(), original.contact(), null, null,
                List.of(leg), leg.price());
    }

    /** The single leg used when a stop is removed from a stored reservation. */
    public LegDto directLeg(long runId, String from, String to, boolean senior) {
        Run run = run(runId);
        if (!run.serves(from, to)) {
            throw new PlanException(Msg.ROUTE_NOT_SERVED, "runId", 400);
        }
        return leg(1, run, from, to, senior);
    }

    // ------------------------------------------------------------------ rules

    /** Visit + walk there and back + safety margin (QFD H2). */
    public static int requiredMinutes(Place p) {
        return p.visitMinutes() + 2 * p.walkMinutes() + SAFETY_MARGIN_MINUTES;
    }

    public BigDecimal price(Run run, String from, String to, boolean senior) {
        BigDecimal full = run.stopAt(to).priceFromStart().subtract(run.stopAt(from).priceFromStart());
        return money(senior ? full.multiply(SENIOR_FACTOR) : full);
    }

    private List<StopOptionDto> stopOptions(Run first, String from, String to, LocalDate date, boolean senior,
                                            SeatCounter seats, String lang) {
        int fromSeq = first.stopAt(from).seq();
        int toSeq = first.stopAt(to).seq();
        List<StopOptionDto> options = new ArrayList<>();
        for (StopTime s : first.stops()) {
            if (s.seq() <= fromSeq || s.seq() >= toSeq || s.arrival() == null) {
                continue;
            }
            for (Place p : places.values()) {
                if (!p.stationId().equals(s.stationId())) {
                    continue;
                }
                LocalTime earliest = s.arrival().plusMinutes(requiredMinutes(p));
                Run next = null;
                for (Run r : runs) {
                    if (r.id() == first.id() || !r.serves(s.stationId(), to)) {
                        continue;
                    }
                    LocalTime dep = r.stopAt(s.stationId()).departure();
                    if (dep.isBefore(earliest)) {
                        continue;
                    }
                    if (r.capacity() - seats.used(r.id(), date) <= 0) {
                        continue;
                    }
                    if (next == null || dep.isBefore(next.stopAt(s.stationId()).departure())) {
                        next = r;
                    }
                }
                if (next == null) {
                    continue;
                }
                StopTime nextAtStop = next.stopAt(s.stationId());
                BigDecimal total = price(first, from, s.stationId(), senior)
                        .add(price(next, s.stationId(), to, senior));
                options.add(new StopOptionDto(toDto(p, lang), stationName(s.stationId()),
                        s.arrival().format(HM), nextAtStop.departure().format(HM), nextAtStop.platform(),
                        next.id(), next.name(), minutes(s.arrival(), nextAtStop.departure()),
                        next.stopAt(to).arrival().format(HM), money(total)));
            }
        }
        // Prefer the stops with the least waiting (time available minus time needed),
        // then show the chosen ones in the order the train reaches them.
        options.sort(Comparator.comparingInt((StopOptionDto o) -> o.minutesAvailable() - requiredMinutes(places.get(o.place().id())))
                .thenComparing(o -> o.place().name()));
        List<StopOptionDto> best = new ArrayList<>(options.subList(0, Math.min(MAX_SUGGESTIONS, options.size())));
        best.sort(Comparator.comparingInt((StopOptionDto o) -> first.stopAt(o.place().stationId()).seq())
                .thenComparing(o -> o.place().name()));
        return List.copyOf(best);
    }

    // ------------------------------------------------------------------ seats (version 5.1)

    public int carriages(Run run) {
        return (run.capacity() + SEATS_PER_CARRIAGE - 1) / SEATS_PER_CARRIAGE;
    }

    private Api.SeatDto seat(Run run, int carriage, int number, boolean taken) {
        int row = (number - 1) / SEATS_PER_ROW + 1;
        int column = (number - 1) % SEATS_PER_ROW + 1;
        int rows = SEATS_PER_CARRIAGE / SEATS_PER_ROW;
        boolean window = column == 1 || column == SEATS_PER_ROW;
        boolean door = row == 1 || row == rows;
        boolean toilet = row == rows;
        boolean quiet = carriage == carriages(run) && carriages(run) > 1;
        boolean priority = row == 1;
        return new Api.SeatDto(carriage, number, row, column, window, door, toilet, quiet, priority, taken);
    }

    /** Seat details for a stored reservation. */
    public Api.SeatDto seatInfo(long runId, int carriage, int number) {
        return seat(run(runId), carriage, number, false);
    }

    /** The seat map of one train on one day, with the seats that are already taken. */
    public Api.SeatMapDto seatMap(long runId, String dateText, TakenSeats taken, LocalDateTime now) {
        LocalDate date = parseDate(dateText, now);
        Run run = run(runId);
        java.util.Set<String> used = taken.taken(runId, date);
        List<Api.CarriageDto> list = new ArrayList<>();
        for (int c = 1; c <= carriages(run); c++) {
            List<Api.SeatDto> seatsInCarriage = new ArrayList<>();
            for (int n = 1; n <= SEATS_PER_CARRIAGE; n++) {
                seatsInCarriage.add(seat(run, c, n, used.contains(c + "-" + n)));
            }
            list.add(new Api.CarriageDto(c, c == carriages(run) && carriages(run) > 1, List.copyOf(seatsInCarriage)));
        }
        return new Api.SeatMapDto(run.id(), run.name(), List.copyOf(list));
    }

    /**
     * Gives every train of the plan a seat: the seat chosen on the map if it is still free; otherwise (or when
     * nothing was chosen) the free seat that best matches the preferences, as close as possible to the chosen one.
     */
    private Plan withSeats(Plan p, ReservationRequest r, TakenSeats taken) {
        java.util.Set<String> prefs = new java.util.HashSet<>();
        if (r.seatPrefs() != null) {
            for (String s : r.seatPrefs()) {
                if (s != null && SEAT_PREFS.contains(s.toUpperCase())) {
                    prefs.add(s.toUpperCase());
                }
            }
        }
        List<LegDto> out = new ArrayList<>();
        for (int i = 0; i < p.legs().size(); i++) {
            LegDto l = p.legs().get(i);
            Run run = run(l.runId());
            java.util.Set<String> used = taken.taken(run.id(), p.date());
            Api.SeatChoice want = r.seats() != null && i < r.seats().size() ? r.seats().get(i) : null;
            Api.SeatDto chosen = null;
            Api.SeatDto near = null;
            if (want != null && want.carriage() != null && want.number() != null) {
                if (want.carriage() < 1 || want.carriage() > carriages(run)
                        || want.number() < 1 || want.number() > SEATS_PER_CARRIAGE) {
                    throw new PlanException(Msg.SEAT_INVALID, "seats", 400);
                }
                boolean isTaken = used.contains(want.carriage() + "-" + want.number());
                Api.SeatDto s = seat(run, want.carriage(), want.number(), isTaken);
                if (isTaken) {
                    near = s;
                } else {
                    chosen = s;
                }
            }
            if (chosen == null) {
                chosen = bestSeat(run, used, prefs, near);
            }
            if (chosen == null) {
                throw new PlanException(Msg.FULL, "runId", 409);
            }
            out.add(new LegDto(l.seq(), l.runId(), l.runName(), l.fromId(), l.fromName(), l.toId(), l.toName(),
                    l.departure(), l.arrival(), l.platform(), l.price(), chosen));
        }
        return new Plan(p.date(), p.senior(), p.fromId(), p.toId(), p.passengerName(), p.bookingFor(), p.contact(),
                p.place(), p.minutesAtStop(), List.copyOf(out), p.total());
    }

    /** The free seat with the most matching preferences; when "near" is given, the closest similar one. */
    private Api.SeatDto bestSeat(Run run, java.util.Set<String> used, java.util.Set<String> prefs, Api.SeatDto near) {
        Api.SeatDto best = null;
        int bestScore = Integer.MIN_VALUE;
        for (int c = 1; c <= carriages(run); c++) {
            for (int n = 1; n <= SEATS_PER_CARRIAGE; n++) {
                if (used.contains(c + "-" + n)) {
                    continue;
                }
                Api.SeatDto s = seat(run, c, n, false);
                int score = 0;
                if (prefs.contains("WINDOW") && s.window()) score += 100;
                if (prefs.contains("AISLE") && !s.window()) score += 100;
                if (prefs.contains("DOOR") && s.door()) score += 100;
                if (prefs.contains("TOILET") && s.toilet()) score += 100;
                if (prefs.contains("QUIET") && s.quiet()) score += 100;
                if (near != null) {
                    if (s.window() == near.window()) score += 50;
                    int distance = Math.abs(s.carriage() - near.carriage()) * 20
                            + Math.abs(s.row() - near.row()) * 2 + Math.abs(s.column() - near.column());
                    score += Math.max(0, 40 - distance);
                }
                if (score > bestScore) {
                    bestScore = score;
                    best = s;
                }
            }
        }
        return best;
    }

    // ------------------------------------------------------------------ helpers

    private void requireSeat(Run run, LocalDate date, SeatCounter seats) {
        if (seats.used(run.id(), date) >= run.capacity()) {
            throw new PlanException(Msg.FULL, "runId", 409);
        }
    }

    private LegDto leg(int seq, Run run, String from, String to, boolean senior) {
        StopTime a = run.stopAt(from);
        StopTime b = run.stopAt(to);
        return new LegDto(seq, run.id(), run.name(), from, stationName(from), to, stationName(to),
                a.departure().format(HM), b.arrival().format(HM), a.platform(), price(run, from, to, senior), null);
    }

    private Run run(long id) {
        for (Run r : runs) {
            if (r.id() == id) {
                return r;
            }
        }
        throw new PlanException(Msg.RUN_NOT_FOUND, "runId", 404);
    }

    private void checkStations(String from, String to) {
        if (from == null || !stations.containsKey(from)) {
            throw new PlanException(Msg.FROM_REQUIRED, "from", 400);
        }
        if (to == null || !stations.containsKey(to)) {
            throw new PlanException(Msg.TO_REQUIRED, "to", 400);
        }
        if (from.equals(to)) {
            throw new PlanException(Msg.SAME_STATION, "to", 400);
        }
    }

    private static LocalDate parseDate(String text, LocalDateTime now) {
        LocalDate date;
        try {
            date = LocalDate.parse(text);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new PlanException(Msg.DATE_REQUIRED, "date", 400);
        }
        if (date.isBefore(now.toLocalDate())) {
            throw new PlanException(Msg.DATE_PAST, "date", 400);
        }
        if (date.isAfter(now.toLocalDate().plusDays(60))) {
            throw new PlanException(Msg.DATE_TOO_FAR, "date", 400);
        }
        return date;
    }

    private PlaceDto toDto(Place p, String lang) {
        boolean en = Msg.Lang.EN.equals(lang);
        return new PlaceDto(p.id(), p.stationId(), stationName(p.stationId()), p.name(),
                pick(en, p.shortDescriptionEn(), p.shortDescription()),
                pick(en, p.longDescriptionEn(), p.longDescription()), p.image(),
                p.visitMinutes(), p.walkMeters(), p.walkMinutes(), p.stepFree(), p.toilet(), p.benches(),
                pick(en, p.openingHoursEn(), p.openingHours()), pick(en, p.entryPriceEn(), p.entryPrice()),
                p.lastChecked() == null ? null : p.lastChecked().toString());
    }

    /** English text if wanted and available, otherwise the Polish one. */
    private static String pick(boolean en, String english, String polish) {
        return en && english != null && !english.isBlank() ? english : polish;
    }

    static int minutes(LocalTime a, LocalTime b) {
        return (int) Duration.between(a, b).toMinutes();
    }

    static BigDecimal money(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }
}
