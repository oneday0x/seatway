# Application implementation

> Seatway version 4 · Class 10 documentation · University UX project – Mohamed Eisa and Ahmed Mohamed.
> [Back to the documentation index](./README.md)

## 2. Application Implementation

### 2.1 What version 4 is

Seatway is a demonstration ticket-booking application for journeys in Poland. It can suggest a safe sightseeing stop between the origin and destination, show the trip as a timeline, and let a traveller review, simulate payment for, and manage a reservation. Version 4 implements the whole path described in the earlier project documents: search, choice of a stop, timeline, passenger, review, simulated payment, confirmation and trip management.

**New in version 4.** Version 4 adds the ideas of the participants of the Class 6 paper-prototype sessions (a large calendar, an optional departure time, the list of all stations of a train, a „direct” label, a hint about the stop on the way and saving the plan as a PDF), help built into the application (a welcome screen and a „?” button on every screen, section 4) and the handling of seven error situations that can happen to users (section 2.5).

### 2.2 Technology and running the demo

| **Item**                  | **Description**                                                                                                                      |
|---------------------------|--------------------------------------------------------------------------------------------------------------------------------------|
| Application               | Spring Boot web application with a Java backend (project folder app_version_4)                                                       |
| Requirements for the demo | Docker Desktop (nothing else to install), or Java 17 or newer and Maven. No PostgreSQL setup is needed when the demo profile is used |
| Demo database             | In-memory H2 database in the demo profile; reservations are lost when the demo server is stopped or restarted                        |
| Optional database         | PostgreSQL, described in the version 4 README (not needed for the demo profile)                                                      |
| Interface                 | Browser-based interface at http://localhost:8080, in Polish and English                                                              |
| Interface in the browser  | The browser remembers trip numbers, the language (PL/EN) and the text size (A+/A−)                                                   |
| More information          | Project setup and the REST API are described in the version 4 README                                                                 |

**How to start the demo.**

1.  Install and start **Docker Desktop** and wait until it says it is running.

2.  Open PowerShell in the app_version_4 folder. Use a short path without an apostrophe (for example C:\Seatway\app_version_4) and delete the target folder if it exists.

3.  Run: docker run --rm -it -v "\${PWD}:/app" -w /app -p 8080:8080 maven:3.9-eclipse-temurin-21 mvn spring-boot:run "-Dspring-boot.run.profiles=demo"

4.  Wait until the window shows "Started SeatwayApplication" (the first start takes a few minutes), then open http://localhost:8080.

5.  To stop the application, press Ctrl+C in the PowerShell window.

**Without Docker:** if Java 17 or newer and Maven are installed, run mvn spring-boot:run -Dspring-boot.run.profiles=demo in the same folder instead.

If port 8080 is already in use, close the other application using it, or change -p 8080:8080 to -p 8081:8080 in the command and open http://localhost:8081.

### 2.3 Implemented functionality

The table links the functionality defined in the earlier phases (Class 5 functionalities F1–F12) to what version 4 provides. The last column gives the evidence: the figure with the screenshot or the section of the user manual.

| **Functionality**                                | **What version 4 provides**                                                                                                                                                                                                                                                                                              | **Evidence**                    |
|--------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------|
| F1 Trip search                                   | Origin and destination station lists; Today / Tomorrow or a large calendar (past days cannot be chosen); optional „From what time”; 60+ discount choice (sample fare shows 30% off); a hint that a stop on the way is possible; missing or identical stations and past dates are explained next to the field             | Fig. 4, 6; manual 3.3           |
| F2 Trip cards                                    | For each train: departure and arrival time, duration, train name, platform, sample fare and seat availability; a „direct” label and „Stations”, the list of all stations of the train; a Choose button on available trains                                                                                               | Fig. 5, 6                       |
| F3 Trip selection with clear status              | Yellow strip „Selected – not booked yet” with train, route and date, kept on every step until payment is completed                                                                                                                                                                                                       | Fig. 7–12                       |
| Suggested stop (new in the discovery idea)       | Up to three places along the route, shown only when there is enough time for the visit, the walk and a safety margin; station, time available, onward train, access facts and total price on each card; „More about this place”, „Choose this” and „No, I’ll go straight”                                                | Fig. 7, 8; manual 3.4           |
| Place information                                | Visit estimate, walking distance, stairs or step-free access, toilet, benches, opening hours, entry price and the date it was last checked (sample data)                                                                                                                                                                 | Fig. 8                          |
| Timeline (Your day)                              | Departure, arrival at the stop, time available to visit, next train and final arrival; „Change the stop” and „Continue”                                                                                                                                                                                                  | Fig. 9                          |
| F4 Passenger form with validation                | Booking for „myself” or „someone else (e.g. my mum or dad)”; full name „Needed on the ticket”; optional family phone or email used only to prepare a share link or message                                                                                                                                               | Fig. 10; manual 3.5             |
| F5 Summary and confirmation                      | „Check before booking” with passenger, date, route, stop, times, price and the cancellation rule; „Go to payment” or „Go back and correct”                                                                                                                                                                               | Fig. 11                         |
| Simulated payment                                | Payment card, BLIK or online transfer; explicit notice that the payment is simulated and nothing is taken from the account; „Pay” and „Back to the summary”                                                                                                                                                              | Fig. 12; manual 3.6             |
| Booked confirmation                              | „PAID AND BOOKED” with the trip number (for example SW-6505), payment number, timeline and demo notice                                                                                                                                                                                                                   | Fig. 13                         |
| F6 Reservation list                              | „My trips” lists trips remembered by the browser with status (for example Booked ✓) and an Open button; trips can be saved in the browser                                                                                                                                                                                | Fig. 14; manual 3.7             |
| F7 Remove stop / cancel                          | Before the travel date: „Remove only the stop” keeps the reservation and the direct trip; „Cancel the whole trip” cancels it. Both need confirmation in a dialog; a paid demo booking shows a simulated refund message                                                                                                   | Manual 3.7                      |
| F8 Accessible interface                          | A+ / A− text size, PL / EN language switch, „Skip to content” link, keyboard use with Tab, Enter and Space, „Back” on every step                                                                                                                                                                                         | Header of Fig. 4–14; manual 3.8 |
| F10 Share and print                              | „Print / save as PDF” (the print window offers „Save as PDF”) and „Send to family” (the device’s sharing, email or SMS option); lookup by trip number SW-1234, or by the four digits alone                                                                                                                               | Fig. 13, 14                     |
| F12 Polish and English text                      | The whole interface can be switched between Polish and English; the choice is remembered                                                                                                                                                                                                                                 | Fig. 4–14                       |
| Help (new in version 4)                          | A welcome screen with three short slides on the first visit (can be skipped and shown again) and a „?” button on every screen that explains the screen that is open                                                                                                                                                      | Fig. 15, 16; section 4          |
| Error prevention and recovery (new in version 4) | Seven situations that could leave a user stuck, paying for nothing or with a wrong booking are prevented or explained, with one clear next step (section 2.5)                                                                                                                                                            | Fig. 1–3; section 2.5           |
| F9 Capacity and consistency                      | Seat availability is shown on the train list; backend rules and the REST API are described in the version 4 README                                                                                                                                                                                                       | Fig. 5; README                  |
| F11 Trip administration                          | Not implemented on purpose. Administration (editing the timetable, places and seats) is work for the operator’s staff, not for older travellers, who are the users of this application. The demo loads fixed sample data at start (DataSeeder); an admin page can be added later without changing the traveller screens. | –                               |

### 2.4 Limitations of the demo

- Timetable, availability, prices and place details are examples; check current information with a real provider before travelling.

- The payment is simulated. No card or bank details are requested and no money is charged or refunded.

- The browser remembers trip numbers, but the demo server keeps reservations in an in-memory H2 database. They are lost when the server is stopped or restarted, so an old trip number may no longer open. This is expected for the demo profile.

- The confirmation is not a real ticket. Seatway must not be used for real travel.

### 2.5 Errors and recovery

Users make mistakes, and some things go wrong without their fault: the connection is slow, the page is closed during the payment, someone else takes the last seat. For older users such a moment is stressful, so Seatway follows Nielsen’s heuristics 5 (error prevention) and 9 (help users recognise, diagnose and recover from errors). The application prevents a problem where it can; otherwise it explains the problem in plain words next to the place where it happened, keeps everything the user has typed and offers one clear next step.

**Already handled in versions 1–3:** missing stations, the same station in From and To, past dates and dates too far ahead, an empty or too long name, a train that has already left, a full train, no internet connection, a booking without payment, an unknown trip number and cancelling a trip twice. Each of these shows a message next to the field or a clear notice instead of an error page.

**Added in version 4:** seven situations that could leave the user stuck, paying for nothing or with a wrong booking.

| **\#** | **Situation**                                                                                                   | **How Seatway prevents it**                                                                                                                                       | **What the user sees**                                                                                                               | **How the user recovers**                                                                                                    |
|--------|-----------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------|
| **1**  | Leaving the page during payment (Back, refresh, closing the tab, the phone locks)                               | „Back” stays on the payment; the browser asks before closing; the paid booking is remembered until it is confirmed; the server never saves the same payment twice | „Payment in progress – do not close this page.” On return: „Finishing your booking…”                                                 | Nothing to do: the same booking is finished and the trip number is shown                                                     |
| **2**  | The payment went through, but the booking failed (the last seat was taken or the train left during the payment) | The booking is checked again just before paying; a payment that did not lead to a booking is kept for 15 minutes and used again                                   | „The booking could not be saved, so no money was taken.” and the reason                                                              | „Choose another train”: the search and the passenger are kept; the next attempt uses the first payment, so nobody pays twice |
| **3**  | The server is slow or does not answer                                                                           | The app stops waiting after 15 seconds; a late answer never replaces a newer screen                                                                               | „The server is not answering. Your details are saved – try again in a moment.” During payment: „Do not pay again – press Try again…” | „Try again”; during payment it checks whether the booking was saved                                                          |
| **4**  | The same trip is booked twice (two tabs, or the user forgot)                                                    | Before payment, the trips this browser remembers are compared: same train, day and name                                                                           | „You already have this trip – booking SW-6617 on this train for Halina Kowalska”                                                     | „Show booking SW-6617” or, if two tickets are really wanted, „Book anyway”                                                   |
| **5**  | An old booking is continued later (the train has left, the date has passed, seats are gone)                     | The booking is checked again on „Check before booking” and before any money is taken                                                                              | „This booking is no longer possible: This train has already left…” and „Your details have been kept.”                                | „Choose another train”                                                                                                       |
| **6**  | A name that is not a name („123”, „@@@”)                                                                        | Same rule in the browser and on the server: letters, spaces, hyphens, apostrophes and dots, at least two letters                                                  | „Type the name in letters, for example: Halina Kowalska.” next to the field                                                          | Correct the name; the rest of the form is kept                                                                               |
| **7**  | „My trips” is empty or a trip has disappeared (browser data cleared, another device, demo server restarted)     | Trips the server no longer knows are removed from the list, with an explanation                                                                                   | „We could not find 1 of the saved trips…” or, for an empty list, why it is empty                                                     | Type the trip number under „Do you have a trip number?”                                                                      |

![01-errors-before-paying](screenshots/01-errors-before-paying.png)

*Figure 1. Problems caught before paying: a trip that is already booked, a train that has already left and a name that is not written in letters*

![02-errors-during-payment](screenshots/02-errors-during-payment.png)

*Figure 2. Problems during the payment: the booking failed after paying, the answer from the server was lost, and the booking is finished after the page was opened again*

![03-server-not-answering-and-my-trips](screenshots/03-server-not-answering-and-my-trips.png)

*Figure 3. A server that does not answer, and „My trips” after the demo server was restarted*

**How it was checked.** Two new unit tests (the name rule and a train that has left) were added to the existing eight. Automated browser checks on a phone-sized and a laptop screen went through every situation in the table, including a lost answer during the payment followed by opening the page again (the trip was booked once, not twice) and a failed booking followed by a new attempt (one payment, not two).
