package com.seatway.core;

import com.seatway.core.Timetable.Place;
import com.seatway.core.Timetable.Run;
import com.seatway.core.Timetable.Station;
import com.seatway.core.Timetable.StopTime;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Sample timetable and places for the demo (the project has no access to real operator data).
 * Five lines are modelled, each in both directions:
 * <ul>
 *   <li>A: Wrocław – Brzeg – Opole – Gliwice – Katowice – Kraków</li>
 *   <li>B: Jelenia Góra – Wałbrzych – Jaworzyna Śląska – Wrocław</li>
 *   <li>C: Kraków – Kalwaria Zebrzydowska – Nowy Targ – Zakopane (version 5)</li>
 *   <li>D: Warszawa – Częstochowa – Katowice (version 5)</li>
 *   <li>E: Poznań – Leszno – Wrocław (version 5)</li>
 * </ul>
 * The lines meet in Wrocław, Katowice and Kraków, so every pair of stations can be reached with at most two changes,
 * in both directions. The timetables are planned so that the usual changes leave 15–90 minutes.
 * Times, prices, opening hours and entry prices are invented examples and are labelled as such in the interface.
 * Place texts are given in Polish and English.
 */
public final class SampleData {

    private SampleData() {
    }

    public static List<Station> stations() {
        return List.of(
                new Station("WRO", "Wrocław Główny", "Wrocław"),
                new Station("BRZ", "Brzeg", "Brzeg"),
                new Station("OPO", "Opole Główne", "Opole"),
                new Station("GLI", "Gliwice", "Gliwice"),
                new Station("KAT", "Katowice", "Katowice"),
                new Station("KRK", "Kraków Główny", "Kraków"),
                new Station("JGO", "Jelenia Góra", "Jelenia Góra"),
                new Station("WAL", "Wałbrzych Główny", "Wałbrzych"),
                new Station("JAW", "Jaworzyna Śląska", "Jaworzyna Śląska"),
                new Station("KAL", "Kalwaria Zebrzydowska", "Kalwaria Zebrzydowska"),
                new Station("NTG", "Nowy Targ", "Nowy Targ"),
                new Station("ZAK", "Zakopane", "Zakopane"),
                new Station("WAW", "Warszawa Centralna", "Warszawa"),
                new Station("CZE", "Częstochowa", "Częstochowa"),
                new Station("POZ", "Poznań Główny", "Poznań"),
                new Station("LES", "Leszno", "Leszno"));
    }

    /** A line pattern: station, arrival offset, departure offset (minutes from the first departure), full fare. */
    private record Pattern(String station, Integer arr, Integer dep, int price) {
    }

    public static List<Run> runs() {
        List<Run> runs = new ArrayList<>();
        List<Pattern> aForward = List.of(
                new Pattern("WRO", null, 0, 0), new Pattern("BRZ", 31, 32, 14), new Pattern("OPO", 55, 58, 24),
                new Pattern("GLI", 112, 114, 40), new Pattern("KAT", 136, 140, 47), new Pattern("KRK", 197, null, 65));
        List<Pattern> aBack = List.of(
                new Pattern("KRK", null, 0, 0), new Pattern("KAT", 57, 61, 18), new Pattern("GLI", 83, 85, 25),
                new Pattern("OPO", 139, 142, 41), new Pattern("BRZ", 165, 166, 51), new Pattern("WRO", 197, null, 65));
        List<Pattern> bForward = List.of(
                new Pattern("JGO", null, 0, 0), new Pattern("WAL", 52, 54, 12), new Pattern("JAW", 78, 79, 18),
                new Pattern("WRO", 122, null, 29));
        List<Pattern> bBack = List.of(
                new Pattern("WRO", null, 0, 0), new Pattern("JAW", 43, 44, 11), new Pattern("WAL", 68, 70, 17),
                new Pattern("JGO", 122, null, 29));

        List<Pattern> cForward = List.of(
                new Pattern("KRK", null, 0, 0), new Pattern("KAL", 45, 46, 12), new Pattern("NTG", 150, 152, 30),
                new Pattern("ZAK", 190, null, 38));
        List<Pattern> cBack = List.of(
                new Pattern("ZAK", null, 0, 0), new Pattern("NTG", 38, 40, 8), new Pattern("KAL", 144, 145, 26),
                new Pattern("KRK", 190, null, 38));
        List<Pattern> dForward = List.of(
                new Pattern("WAW", null, 0, 0), new Pattern("CZE", 110, 112, 55), new Pattern("KAT", 170, null, 75));
        List<Pattern> dBack = List.of(
                new Pattern("KAT", null, 0, 0), new Pattern("CZE", 58, 60, 20), new Pattern("WAW", 170, null, 75));
        List<Pattern> eForward = List.of(
                new Pattern("POZ", null, 0, 0), new Pattern("LES", 55, 57, 22), new Pattern("WRO", 120, null, 38));
        List<Pattern> eBack = List.of(
                new Pattern("WRO", null, 0, 0), new Pattern("LES", 63, 65, 16), new Pattern("POZ", 120, null, 38));

        long id = 1;
        id = addLine(runs, id, "IC 61", aForward, 80, "06:10", "08:05", "10:15", "12:40", "15:05", "17:20", "19:30");
        id = addLine(runs, id, "IC 62", aBack, 80, "05:50", "08:20", "10:45", "13:10", "15:35", "18:00");
        id = addLine(runs, id, "RE 64", bForward, 60, "05:40", "07:30", "09:45", "12:10", "14:35", "16:50", "19:05");
        id = addLine(runs, id, "RE 65", bBack, 60, "06:30", "08:40", "11:00", "13:25", "15:50", "18:15");
        // Version 5: the new lines get ids after the old ones, so stored reservations keep their train numbers.
        id = addLine(runs, id, "RE 66", cForward, 60, "07:00", "09:45", "12:30", "14:10", "16:00", "18:30");
        id = addLine(runs, id, "RE 67", cBack, 60, "06:00", "08:30", "11:15", "13:40", "16:10", "18:00");
        id = addLine(runs, id, "IC 68", dForward, 80, "06:00", "08:30", "11:00", "13:30", "16:00", "18:30");
        id = addLine(runs, id, "IC 69", dBack, 80, "06:20", "08:50", "11:20", "13:50", "16:20", "18:40");
        id = addLine(runs, id, "IC 70", eForward, 80, "05:30", "07:30", "09:45", "12:00", "14:20", "16:40", "19:00");
        addLine(runs, id, "IC 71", eBack, 80, "07:00", "09:30", "11:30", "13:45", "16:10", "18:30", "20:00");
        return runs;
    }

    private static long addLine(List<Run> runs, long firstId, String prefix, List<Pattern> pattern, int capacity,
                                String... departures) {
        long id = firstId;
        for (int i = 0; i < departures.length; i++) {
            LocalTime start = LocalTime.parse(departures[i]);
            List<StopTime> stops = new ArrayList<>();
            for (int s = 0; s < pattern.size(); s++) {
                Pattern p = pattern.get(s);
                stops.add(new StopTime(p.station(), s + 1,
                        p.arr() == null ? null : start.plusMinutes(p.arr()),
                        p.dep() == null ? null : start.plusMinutes(p.dep()),
                        String.valueOf(1 + (i + s) % 4), BigDecimal.valueOf(p.price())));
            }
            runs.add(new Run(id, prefix + String.format("%02d", i * 2 + 1), capacity, List.copyOf(stops)));
            id++;
        }
        return id;
    }

    public static List<Place> places() {
        LocalDate checked = LocalDate.of(2026, 11, 2);
        return List.of(
                new Place(1, "OPO", "Wieża Piastowska",
                        "Najstarszy zabytek Opola, z widokiem na całe miasto.",
                        "Gotycka wieża dawnego zamku Piastów na wyspie Pasiece. Z tarasu widokowego widać Odrę i stare "
                                + "miasto. Na górę prowadzą schody, ale u stóp wieży jest park z ławkami nad wodą.",
                        "img/tower.svg", 60, 1100, 15, false, true, true,
                        "wt.–ndz. 10:00–18:00 (przykład)", "ok. 10 zł (przykład)",
                        checked,
                        "The oldest monument in Opole, with a view over the whole city.",
                        "Gothic tower of the former Piast castle on Pasieka Island. From the viewing terrace you can see the Oder river and the old town. Stairs lead to the top, but at the foot of the tower there is a park with benches by the water.",
                        "Tue–Sun 10:00–18:00 (example)", "about PLN 10 (example)"),
                new Place(2, "OPO", "Rynek i Ratusz w Opolu",
                        "Kolorowe kamienice i kawiarnie w samym sercu miasta.",
                        "Rynek otoczony kamienicami, z ratuszem pośrodku. Dużo kawiarni i ławek, płaski teren, "
                                + "dobre miejsce na obiad przed dalszą podróżą.",
                        "img/square.svg", 45, 800, 11, true, true, true,
                        "cały dzień", "bezpłatnie",
                        checked,
                        "Colourful town houses and cafés in the very heart of the city.",
                        "A market square surrounded by town houses, with the town hall in the middle. Many cafés and benches, flat ground, a good place for lunch before travelling on.",
                        "all day", "free"),
                new Place(3, "BRZ", "Zamek Piastów Śląskich w Brzegu",
                        "Renesansowy zamek nazywany śląskim Wawelem.",
                        "Zamek z pięknym dziedzińcem arkadowym i muzeum. Dziedziniec jest płaski, ale do sal "
                                + "muzealnych prowadzą schody. W pobliżu park i kawiarnie.",
                        "img/castle.svg", 75, 1200, 17, false, true, true,
                        "wt.–ndz. 10:00–17:00 (przykład)", "ok. 15 zł (przykład)",
                        checked,
                        "A Renaissance castle known as the \"Silesian Wawel\".",
                        "A castle with a beautiful arcaded courtyard and a museum. The courtyard is flat, but stairs lead to the museum rooms. A park and cafés are nearby.",
                        "Tue–Sun 10:00–17:00 (example)", "about PLN 15 (example)"),
                new Place(4, "GLI", "Rynek w Gliwicach",
                        "Spokojny rynek z ratuszem i fontanną z Neptunem.",
                        "Kameralny rynek ze starymi kamienicami i ratuszem. Płaski teren, ławki przy fontannie, "
                                + "kawiarnie z toaletą.",
                        "img/square.svg", 45, 900, 12, true, true, true,
                        "cały dzień", "bezpłatnie",
                        checked,
                        "A quiet market square with the town hall and a Neptune fountain.",
                        "A small market square with old town houses and the town hall. Flat ground, benches by the fountain, cafés with toilets.",
                        "all day", "free"),
                new Place(5, "KAT", "Muzeum Śląskie",
                        "Nowoczesne muzeum w dawnej kopalni, z windą na wieżę widokową.",
                        "Muzeum zbudowane na terenie dawnej kopalni. Wystawy o historii Śląska, winda na wieżę "
                                + "widokową, wszędzie bez schodów. Dużo miejsc do odpoczynku.",
                        "img/museum.svg", 90, 1500, 20, true, true, true,
                        "wt.–ndz. 10:00–20:00 (przykład)", "ok. 20 zł (przykład)",
                        checked,
                        "A modern museum in a former coal mine, with a lift to a viewing tower.",
                        "A museum built on the site of a former coal mine. Exhibitions about the history of Silesia, a lift to the viewing tower, step-free everywhere. Plenty of places to rest.",
                        "Tue–Sun 10:00–20:00 (example)", "about PLN 20 (example)"),
                new Place(6, "JAW", "Muzeum Przemysłu i Kolejnictwa",
                        "Stare parowozy i wagony tuż obok stacji.",
                        "Kolekcja zabytkowych parowozów i wagonów w dawnej parowozowni, kilka minut pieszo od "
                                + "peronu. Teren płaski, ławki przy torach.",
                        "img/train.svg", 75, 300, 4, true, true, true,
                        "codziennie 10:00–17:00 (przykład)", "ok. 20 zł (przykład)",
                        checked,
                        "Old steam locomotives and carriages right next to the station.",
                        "A collection of historic steam locomotives and carriages in a former engine shed, a few minutes' walk from the platform. Flat ground, benches by the tracks.",
                        "daily 10:00–17:00 (example)", "about PLN 20 (example)"),
                new Place(7, "KAL", "Sanktuarium w Kalwarii Zebrzydowskiej",
                        "Klasztor i kaplice wpisane na listę UNESCO, wśród zielonych wzgórz.",
                        "Barokowy klasztor bernardynów z bazyliką i alejkami prowadzącymi do kaplic. Do klasztoru "
                                + "prowadzi łagodne podejście, przy bazylice są ławki, toaleta i kawiarnia.",
                        "img/tower.svg", 60, 1800, 25, false, true, true,
                        "codziennie 8:00–18:00 (przykład)", "bezpłatnie",
                        checked,
                        "A monastery and chapels on the UNESCO list, among green hills.",
                        "A Baroque Bernardine monastery with a basilica and paths leading to the chapels. A gentle uphill walk leads to the monastery; by the basilica there are benches, a toilet and a café.",
                        "daily 8:00–18:00 (example)", "free"),
                new Place(8, "NTG", "Rynek w Nowym Targu",
                        "Stolica Podhala: rynek z ratuszem i widokiem na Tatry.",
                        "Duży, płaski rynek z ratuszem pośrodku, kawiarnie i ławki. Przy dobrej pogodzie widać "
                                + "Tatry. W czwartki odbywa się tu tradycyjny targ.",
                        "img/square.svg", 45, 1200, 15, true, true, true,
                        "cały dzień", "bezpłatnie",
                        checked,
                        "The capital of Podhale: a market square with the town hall and a view of the Tatras.",
                        "A large, flat market square with the town hall in the middle, cafés and benches. In good weather you can see the Tatra mountains. A traditional market is held here on Thursdays.",
                        "all day", "free"),
                new Place(9, "CZE", "Jasna Góra w Częstochowie",
                        "Najważniejsze sanktuarium w Polsce, z obrazem Matki Boskiej Częstochowskiej.",
                        "Klasztor paulinów z kaplicą Cudownego Obrazu i wieżą. Od stacji prowadzi prosta Aleja "
                                + "Najświętszej Maryi Panny. Na terenie klasztoru są ławki, toalety i miejsca do odpoczynku.",
                        "img/tower.svg", 75, 1500, 20, true, true, true,
                        "codziennie 6:00–20:00 (przykład)", "bezpłatnie (muzeum ok. 10 zł, przykład)",
                        checked,
                        "The most important sanctuary in Poland, with the icon of Our Lady of Częstochowa.",
                        "The Pauline monastery with the Chapel of the Miraculous Image and a tower. A straight avenue leads from the station. Inside the monastery grounds there are benches, toilets and places to rest.",
                        "daily 6:00–20:00 (example)", "free (museum about PLN 10, example)"),
                new Place(10, "LES", "Rynek w Lesznie",
                        "Barokowy ratusz i kolorowe kamienice, blisko stacji.",
                        "Kameralny rynek z barokowym ratuszem i kamienicami. Płaski teren, ławki i kawiarnie "
                                + "z toaletą, kilkanaście minut spacerem od dworca.",
                        "img/square.svg", 45, 900, 12, true, true, true,
                        "cały dzień", "bezpłatnie",
                        checked,
                        "A Baroque town hall and colourful town houses, close to the station.",
                        "A small market square with a Baroque town hall and town houses. Flat ground, benches and cafés with toilets, a short walk from the station.",
                        "all day", "free"));
    }

    public static Planner planner() {
        return new Planner(stations(), runs(), places());
    }
}
