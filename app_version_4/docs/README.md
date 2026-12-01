# Seatway version 4 – documentation

Class 10 (Application Implementation) documentation for the Seatway demo application.
University UX project – Mohamed Eisa and Ahmed Mohamed.

The timetable, fares, places and payment are sample data; Seatway does not sell tickets or move money.

| Class 10 task | Document |
|---|---|
| 1. Implement the application with the full functionality | [Application implementation](./IMPLEMENTATION.md) – technology, how to run it, functionality and **errors and recovery** (section 2.5) |
| 2. Prepare the user manual | [User manual](./USER-MANUAL.md) |
| 3. Prepare an alternative version of user support | [Welcome screen, help and support guide](./WELCOME-AND-SUPPORT.md) – the welcome slides and the „?” help built into the app |
| 4. Prepare scenarios of test tasks for users | [User test scenarios](./USER-TEST-SCENARIOS.md) – twelve tasks (T1–T12), four of them about errors, and the session record sheet |
| 5. Define the measures and criteria for measuring usability | [Usability measures](./USABILITY-MEASURES.md) – measures, criteria and the SUS questionnaire (Polish and English) |
| All of the above in one Word file | [Seatway_Class10_Implementation_and_User_Support.docx](./Seatway_Class10_Implementation_and_User_Support.docx) |
| Screenshots | [screenshots](./screenshots/) – the running version 4 interface (figures 1–16) |

## What is new in version 4

* **Errors and recovery:** seven situations that could leave a user stuck, paying for nothing or with a wrong booking
  (leaving the page during payment, a failed booking after payment, a slow server, booking the same trip twice,
  continuing an old booking, a name that is not a name, an empty "My trips") – see
  [section 2.5](./IMPLEMENTATION.md#25-errors-and-recovery).
* **Ideas from the Class 6 paper-prototype sessions:** a large calendar, an optional departure time, the list of all
  stations of a train, a "direct" label, a hint about the stop on the way and saving the plan as a PDF.
* **Help in the app:** a welcome screen on the first visit and a "?" button on every screen.

The screenshots show a sample Wrocław–Kraków journey in English. Names, dates and booking references in them are
demonstration data, not real travel or payment records.

The documentation of version 3 stays in [`app_version_3/docs`](../../app_version_3/docs/README.md).
