package com.seatway.core;

import com.seatway.core.Api.ConnectionDto;
import com.seatway.core.Api.ReservationRequest;
import com.seatway.core.Api.StopOptionDto;
import com.seatway.core.Planner.Plan;
import com.seatway.core.Planner.PlanException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Unit tests for the booking and discovery rules (no Spring context needed). */
class PlannerTest {

    private final Planner planner = SampleData.planner();
    private final LocalDateTime now = LocalDateTime.of(2026, 11, 22, 7, 0);
    private final Planner.SeatCounter noSeatsTaken = (runId, date) -> 0;
    private static final String DATE = "2026-11-27";

    @Test
    void findsConnectionsWithSeniorPrice() {
        List<ConnectionDto> list = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now);
        assertEquals(7, list.size());
        assertEquals(new BigDecimal("45.50"), list.get(0).price());
    }

    @Test
    void suggestsAtMostThreeStopsThatLeaveEnoughTime() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(1).runId();
        List<StopOptionDto> stops = planner.stops(runId, "WRO", "KRK", DATE, true, noSeatsTaken, now);
        assertFalse(stops.isEmpty());
        assertTrue(stops.size() <= Planner.MAX_SUGGESTIONS);
        for (StopOptionDto s : stops) {
            var place = SampleData.places().stream().filter(p -> p.id() == s.place().id()).findFirst().orElseThrow();
            assertTrue(s.minutesAvailable() >= Planner.requiredMinutes(place));
        }
    }

    @Test
    void reservationWithStopHasTwoLegs() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(1).runId();
        StopOptionDto stop = planner.stops(runId, "WRO", "KRK", DATE, true, noSeatsTaken, now).get(0);
        Plan plan = planner.plan(new ReservationRequest(runId, "WRO", "KRK", DATE, true, stop.place().id(),
                stop.nextRunId(), " Halina  Kowalska ", "SELF", null, null, null, null, null), noSeatsTaken, now);
        assertEquals(2, plan.legs().size());
        assertEquals("Halina Kowalska", plan.passengerName());
        assertEquals(stop.totalPrice(), plan.total());
    }

    @Test
    void emptyNameIsRejectedWithFieldName() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(
                new ReservationRequest(runId, "WRO", "KRK", DATE, true, null, null, " ", "SELF", null, null, null, null, null),
                noSeatsTaken, now));
        assertEquals("passengerName", e.field());
    }

    @Test
    void fullTrainCannotBeBooked() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(
                new ReservationRequest(runId, "WRO", "KRK", DATE, true, null, null, "Jan Nowak", "SELF", null, null, null, null, null),
                (r, d) -> 1000, now));
        assertEquals(409, e.status());
    }

    @Test
    void messagesAndPlaceTextsAreAvailableInEnglish() {
        PlanException e = assertThrows(PlanException.class,
                () -> planner.connections("WRO", "KRK", "2026-11-01", true, noSeatsTaken, now));
        assertTrue(e.message("en").startsWith("This date has passed"));
        assertTrue(e.message("pl").startsWith("Ta data już minęła"));
        assertTrue(planner.place(3, "en").openingHours().contains("example"));
        assertTrue(planner.place(3, "pl").openingHours().contains("przykład"));
    }

    @Test
    void reservationNeedsAValidUnusedPaymentForTheExactPrice() {
        PaymentSimulator payments = new PaymentSimulator();
        BigDecimal price = new BigDecimal("45.50");
        // no payment at all
        PlanException none = assertThrows(PlanException.class, () -> payments.use(null, price, now));
        assertEquals(402, none.status());
        // wrong amount
        String small = payments.pay("CARD", new BigDecimal("10.00"), now).reference();
        assertEquals(409, assertThrows(PlanException.class, () -> payments.use(small, price, now)).status());
        // correct payment works once
        String ok = payments.pay("BLIK", price, now).reference();
        assertEquals("BLIK", payments.use(ok, price, now).method());
        assertThrows(PlanException.class, () -> payments.use(ok, price, now));
        // unknown method
        assertThrows(PlanException.class, () -> payments.pay("CASH", price, now));
    }

    @Test
    void pastDateIsRejected() {
        assertThrows(PlanException.class,
                () -> planner.connections("WRO", "KRK", "2026-11-01", true, noSeatsTaken, now));
    }

    @Test
    void nameMustBeWrittenInLetters() {
        assertTrue(Planner.looksLikeName("Halina Kowalska"));
        assertTrue(Planner.looksLikeName("Anna Nowak-Kowalska"));
        assertTrue(Planner.looksLikeName("J. O'Neil"));
        assertTrue(Planner.looksLikeName("Stanisław Żółć"));
        assertFalse(Planner.looksLikeName("123"));
        assertFalse(Planner.looksLikeName("@@@"));
        assertFalse(Planner.looksLikeName("Jan 2"));
        assertFalse(Planner.looksLikeName("A."));
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(
                new ReservationRequest(runId, "WRO", "KRK", DATE, true, null, null, "12345", "SELF", null, null, null, null, null),
                noSeatsTaken, now));
        assertEquals("passengerName", e.field());
        assertEquals(Msg.NAME_LETTERS, e.msg());
    }

    @Test
    void checkingAgainNoticesATrainThatHasLeft() {
        var list = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now);
        var first = list.get(0);
        ReservationRequest r = new ReservationRequest(first.runId(), "WRO", "KRK", DATE, true, null, null,
                "Halina Kowalska", "SELF", null, null, null, null, null);
        planner.plan(r, noSeatsTaken, now); // fine in the morning
        LocalDateTime later = LocalDateTime.parse(DATE + "T23:00");
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(r, noSeatsTaken, later));
        assertEquals(Msg.DEPARTED, e.msg());
    }

    @Test
    void everyPairOfStationsWorksInBothDirections() {
        List<String> ids = planner.stations().stream().map(st -> st.id()).toList();
        assertEquals(16, ids.size());
        for (String a : ids) {
            for (String b : ids) {
                if (a.equals(b)) {
                    continue;
                }
                var list = planner.connections(a, b, DATE, true, noSeatsTaken, now);
                assertFalse(list.isEmpty(), "no journey " + a + " -> " + b);
                for (var c : list) {
                    assertTrue(c.changes() <= Planner.MAX_CHANGES, a + " -> " + b);
                    assertEquals(c.changes() + 1, c.legs().size());
                    for (int i = 1; i < c.legs().size(); i++) {
                        var prev = c.legs().get(i - 1);
                        var next = c.legs().get(i);
                        assertEquals(prev.toId(), next.fromId());
                        long wait = java.time.Duration.between(java.time.LocalTime.parse(prev.arrival()),
                                java.time.LocalTime.parse(next.departure())).toMinutes();
                        assertTrue(wait >= Planner.MIN_CHANGE_MINUTES, "change too short " + a + " -> " + b);
                    }
                }
            }
        }
    }

    @Test
    void journeyWithChangesIsBookedAsOneReservation() {
        var list = planner.connections("POZ", "ZAK", DATE, true, noSeatsTaken, now);
        var c = list.get(0);
        assertEquals(2, c.changes());
        assertFalse(c.stopPossible());
        List<com.seatway.core.Api.ChangeDto> changes = c.legs().subList(1, c.legs().size()).stream()
                .map(l -> new com.seatway.core.Api.ChangeDto(l.fromId(), l.runId())).toList();
        Plan plan = planner.plan(new ReservationRequest(c.runId(), "POZ", "ZAK", DATE, true, null, null,
                "Halina Kowalska", "SELF", null, null, changes, null, null), noSeatsTaken, now);
        assertEquals(3, plan.legs().size());
        assertEquals(c.price(), plan.total());
        // a stop on the way is refused on a journey with changes
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(new ReservationRequest(c.runId(),
                "POZ", "ZAK", DATE, true, 1L, null, "Halina Kowalska", "SELF", null, null, changes, null, null), noSeatsTaken, now));
        assertEquals(Msg.STOP_ONLY_DIRECT, e.msg());
    }

    @Test
    void changeThatIsTooShortIsRefused() {
        // IC 6101 reaches Kraków at 09:27; RE 6601 leaves Kraków for Zakopane at 07:00 – impossible
        var toKrk = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0);
        var krkZak = planner.connections("KRK", "ZAK", DATE, true, noSeatsTaken, now).get(0);
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(new ReservationRequest(toKrk.runId(),
                "WRO", "ZAK", DATE, true, null, null, "Jan Nowak", "SELF", null, null,
                List.of(new com.seatway.core.Api.ChangeDto("KRK", krkZak.runId())), null, null), noSeatsTaken, now));
        assertEquals(Msg.CHANGE_TOO_SHORT, e.msg());
    }

    @Test
    void sameLineWorksBothWaysWithoutChanges() {
        assertTrue(planner.connections("WRO", "KAT", DATE, true, noSeatsTaken, now).stream().allMatch(c -> c.changes() == 0));
        assertTrue(planner.connections("KAT", "WRO", DATE, true, noSeatsTaken, now).stream().allMatch(c -> c.changes() == 0));
    }

    // ------------------------------------------------------------------ version 5.1: seats

    private ReservationRequest seatRequest(long runId, List<String> prefs, List<com.seatway.core.Api.SeatChoice> seats) {
        return new ReservationRequest(runId, "WRO", "KRK", DATE, true, null, null, "Halina Kowalska", "SELF",
                null, null, null, prefs, seats);
    }

    @Test
    void chooseForMeFollowsThePreferences() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        var seat = planner.plan(seatRequest(runId, List.of("WINDOW", "QUIET"), null), noSeatsTaken, now).legs().get(0).seat();
        assertTrue(seat.window());
        assertTrue(seat.quiet());
        var aisle = planner.plan(seatRequest(runId, List.of("AISLE", "TOILET"), null), noSeatsTaken, now).legs().get(0).seat();
        assertFalse(aisle.window());
        assertTrue(aisle.toilet());
        // without preferences every train still gets a seat
        assertTrue(planner.plan(seatRequest(runId, null, null), noSeatsTaken, now).legs().get(0).seat() != null);
    }

    @Test
    void chosenSeatIsKeptOrReplacedByASimilarFreeSeat() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        var choice = List.of(new com.seatway.core.Api.SeatChoice(2, 8));
        var kept = planner.plan(seatRequest(runId, null, choice), noSeatsTaken, now).legs().get(0).seat();
        assertEquals(2, kept.carriage());
        assertEquals(8, kept.number());
        Planner.TakenSeats taken = (id, d) -> java.util.Set.of("2-8");
        var other = planner.plan(seatRequest(runId, null, choice), noSeatsTaken, taken, now).legs().get(0).seat();
        assertFalse(other.carriage() == 2 && other.number() == 8);
        assertTrue(other.window()); // seat 8 is a window seat, so the replacement is one too
        assertEquals(2, other.carriage());
        PlanException e = assertThrows(PlanException.class, () -> planner.plan(seatRequest(runId, null,
                List.of(new com.seatway.core.Api.SeatChoice(9, 99))), noSeatsTaken, now));
        assertEquals(Msg.SEAT_INVALID, e.msg());
    }

    @Test
    void seatMapMarksTakenSeatsAndEveryTrainOfAJourneyGetsASeat() {
        long runId = planner.connections("WRO", "KRK", DATE, true, noSeatsTaken, now).get(0).runId();
        var map = planner.seatMap(runId, DATE, (id, d) -> java.util.Set.of("1-1"), now);
        assertEquals(4, map.carriages().size()); // 80 seats = 4 carriages of 20
        assertTrue(map.carriages().get(0).seats().get(0).taken());
        assertTrue(map.carriages().get(3).quiet());
        var c = planner.connections("POZ", "ZAK", DATE, true, noSeatsTaken, now).get(0);
        List<com.seatway.core.Api.ChangeDto> changes = c.legs().subList(1, c.legs().size()).stream()
                .map(l -> new com.seatway.core.Api.ChangeDto(l.fromId(), l.runId())).toList();
        var plan = planner.plan(new ReservationRequest(c.runId(), "POZ", "ZAK", DATE, true, null, null,
                "Halina Kowalska", "SELF", null, null, changes, List.of("WINDOW"), null), noSeatsTaken, now);
        assertEquals(3, plan.legs().size());
        assertTrue(plan.legs().stream().allMatch(l -> l.seat() != null && l.seat().window()));
    }
}
