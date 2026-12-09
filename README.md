# Seatway

Ticket booking with a stop on the way, for older travellers in Poland.
University UX project – Mohamed Eisa and Ahmed Mohamed.

| Folder | Version | Description |
|--------|---------|-------------|
| `app_version_0` | 0 | First prototype: one HTML page with sample trips, search, name validation and an in-memory reservation list (HTML, CSS, JavaScript) |
| `app_version_1` | 1.1 | Full application: 10 screens, stops on the way, Spring Boot REST API, PostgreSQL; includes the corrections from the Class 8 usability evaluation |
| `app_version_2` | 2 | Version 1.1 plus a Polish / English language switch |
| `app_version_3` | 3 | Version 2 plus a simulated payment step with a confirmation check |
| `app_version_4` | 4 | Version 3 plus error handling (7 situations), a calendar, optional time, list of stations, a welcome screen and "?" help |
| `app_version_5` | 5 | Version 4 plus 7 new stations (Zakopane, Warszawa, Poznań…) and journeys with changes, so every pair of stations works in both directions |
| `app_version_5_1` | 5.1 | Version 5 plus seat choice: wishes (window, aisle, near the door, near the toilet, quiet carriage) with "Choose a seat for me", or choose the seat on the carriage map; one seat for every train (7 steps instead of 6) |

To run any version, open its folder and follow its README. The Class 10 documentation
(implementation, errors and recovery, user manual, welcome and help, test scenarios, usability measures and
screenshots) was written for version 4 and is in [app_version_4/docs](app_version_4/docs/README.md); it is
still valid for version 5, which only adds stations and journeys with changes, and for version 5.1, which adds
the seat step (described in app_version_5_1/README.md). The version 3 documentation
stays in [app_version_3/docs](app_version_3/docs/README.md).
