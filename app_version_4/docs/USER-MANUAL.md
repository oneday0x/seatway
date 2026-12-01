# User manual

> Seatway version 4 · Class 10 documentation · University UX project – Mohamed Eisa and Ahmed Mohamed.
> [Back to the documentation index](./README.md)

## 3. User Manual

### 3.1 About Seatway

Seatway is a demonstration ticket-booking application for journeys in Poland. It can suggest a safe sightseeing stop between the origin and destination, show the trip as a timeline, and let a traveller review, simulate payment for, and manage a reservation.

### 3.2 Open the application

For a quick demonstration only **Docker Desktop** is needed; Java and Maven do not have to be installed. No PostgreSQL setup is needed when using the demo profile.

1.  Install and start **Docker Desktop** and wait until it says it is running.

2.  Open PowerShell in the app_version_4 folder. Use a short path without an apostrophe (for example C:\Seatway\app_version_4) and delete the target folder if it exists.

3.  Run: docker run --rm -it -v "\${PWD}:/app" -w /app -p 8080:8080 maven:3.9-eclipse-temurin-21 mvn spring-boot:run "-Dspring-boot.run.profiles=demo"

4.  Wait until the window shows "Started SeatwayApplication" (the first start takes a few minutes), then open http://localhost:8080.

5.  To stop the application, press Ctrl+C in the PowerShell window.

**Without Docker:** if Java 17 or newer and Maven are installed, run mvn spring-boot:run -Dspring-boot.run.profiles=demo in the same folder instead.

If port 8080 is already in use, close the other application using it, or change -p 8080:8080 to -p 8081:8080 in the command and open http://localhost:8081. The optional PostgreSQL setup is described in the version 4 README; PostgreSQL is not needed for the demo profile.

### 3.3 Start a journey search

1.  Choose a **From** station and a different **To** station.

2.  Choose **Today** or **Tomorrow**, or press the date to open the large calendar. Past days are greyed out and cannot be chosen.

3.  Optionally choose **From what time**. Only later trains are shown; if there are none, the app says so and shows all trains of the day.

4.  Leave the 60+ discount selected if it applies to the traveller. The sample fare shows a 30% discount.

5.  Select **Search trains**. Missing stations, identical stations and invalid dates are explained next to the relevant field.

6.  On the train list, compare departure and arrival times, duration, train name, platform, sample fare and seat availability. **direct** means no change of train; **Stations** opens the list of all stations. Select **Choose** on an available train.

![04-search](screenshots/04-search.png)

*Figure 4. Search screen: hint about the stop on the way, From and To, Today / Tomorrow or the calendar, optional „From what time” and the 60+ discount (shown in two parts)*

![05-train-results](screenshots/05-train-results.png)

*Figure 5. Sample train results from Wrocław Główny to Kraków Główny with the „direct” label and „Stations” (shown in three parts)*

![06-calendar-and-stations](screenshots/06-calendar-and-stations.png)

*Figure 6. The large calendar (past days cannot be chosen) and the list of all stations of a train*

### 3.4 Choose whether to stop on the way

Seatway may offer up to three places along the selected train route. It only lists suggestions with enough time for the visit, walking to and from the place, and a safety margin before the onward train. Each card shows the station, time available, onward departure, access facts and total sample price.

- Select **More about this place** to read its visit estimate, walking distance, stairs or step-free access, toilet, benches, opening hours, entry price and last-checked date.

- Select **Choose this** to add the stop.

- Select **No, I’ll go straight** to continue without a stop. If there are no safe suggestions, the app explains that and offers the direct journey.

All place and access details are examples. Check current information with a real provider before travelling.

![07-stop-options](screenshots/07-stop-options.png)

*Figure 7. Suggested places and safe onward-train information (shown in three parts)*

![08-place-details](screenshots/08-place-details.png)

*Figure 8. Place information, access facts and sample opening details*

### 3.5 Review the day and passenger

1.  On **Your day**, check the departure, stop arrival, time available to visit, next train and final arrival. Select **Change the stop** to choose again, or continue.

2.  Choose whether the reservation is for yourself or another person.

3.  Enter the traveller’s name as it should appear on the sample ticket. The family phone number or email is optional and is used only to prepare a share link or message.

4.  Review the passenger, date, route, stop, times and price on **Check before booking**. Go back if anything needs changing.

![09-trip-timeline](screenshots/09-trip-timeline.png)

*Figure 9. Journey timeline with the sightseeing stop and onward train*

![10-passenger](screenshots/10-passenger.png)

*Figure 10. Passenger form with optional family contact (shown in two parts)*

![11-review](screenshots/11-review.png)

*Figure 11. Booking summary before the simulated payment*

### 3.6 Complete the simulated payment and booking

1.  Select **Go to payment**.

2.  Choose a demonstration method: payment card, BLIK or online transfer.

3.  Select **Pay** and leave the page open while the simulated steps finish.

4.  If the page is closed or refreshed during the payment by mistake, open Seatway again: it shows **Finishing your booking…** and completes the same booking. Do not pay a second time.

5.  On the confirmation screen, note the trip number (for example SW-1234). You can print the journey plan or use **Send to family** to open the device’s available sharing, email or SMS option.

6.  To keep the plan, press **Print / save as PDF** and choose **Save as PDF** in the print window.

No payment credentials are requested. Selecting a method does not charge an account, and the confirmation is not a real ticket.

![12-payment](screenshots/12-payment.png)

*Figure 12. Payment choices and explicit demo-payment notice*

![13-booked-ticket](screenshots/13-booked-ticket.png)

*Figure 13. Demonstration booking confirmation with „Print / save as PDF” and the travel plan (shown in two parts)*

### 3.7 Find or manage a trip

- Select **My trips** to see trips remembered by this browser.

- If **My trips** is empty or a trip has disappeared (browser data cleared, another device, demo server restarted), the app explains why. Type the trip number under **Do you have a trip number?**

- To look up a trip shared with you, enter its SW-1234 number. The four digits alone are also accepted.

- Open a trip to review its itinerary, save it in this browser, print it, or share it.

- Before the travel date, use **Remove only the stop** to keep the reservation but travel directly, or **Cancel the whole trip** to cancel it. Confirm the action in the dialog. The app displays a simulated refund message for a paid demo booking.

![14-my-trips](screenshots/14-my-trips.png)

*Figure 14. My trips list (the trip-number lookup is described above)*

**Demo data retention.** The browser remembers trip numbers for My trips, while the demo server stores the reservations in an in-memory H2 database. The reservations are lost when the demo server is stopped or restarted. After a restart, an old number may no longer open. This is expected for the demo profile; it is not permanent ticket storage.

### 3.8 Language and readability controls

- Use **PL / EN** in the top-right corner to switch Polish and English. The choice is remembered by the browser.

- Use **A+** to enlarge text; select **A−** to return to the usual size. This setting is also remembered by the browser.

- Press **?** at the top to read help for the screen that is open. **Show the welcome again** repeats the three welcome slides.

- Use **Back** to return to the preceding step. The app keeps the in-progress search while moving through the booking flow.

- Keyboard users can use the **Skip to content** link, Tab to move between controls, and Enter or Space to activate buttons.

### 3.9 Common problems

| **Problem**                                      | **What to do**                                                                                                                                          |
|--------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------|
| The page does not load                           | Confirm that the PowerShell window shows “Started SeatwayApplication”, then open http://localhost:8080.                                                 |
| Port 8080 is busy                                | Stop the other app using port 8080, or change -p 8080:8080 to -p 8081:8080 in the Docker command and open port 8081.                                    |
| Stations or trains do not load                   | Check that the PowerShell (Docker) window is still open and running, then refresh the page.                                                             |
| No trains are shown                              | Try another future date or route.                                                                                                                       |
| A field is marked in red                         | Read the message next to it, correct that value and continue.                                                                                           |
| A stop is not suggested                          | The sample schedule may not leave enough safe visiting time. Continue directly or select another train.                                                 |
| A demo reservation cannot be found after restart | H2 demo reservations are temporary; create a new sample booking.                                                                                        |
| Payment is interrupted                           | If the booking could not be saved, no money was taken: choose another train or try again. The app uses the first payment again, so you never pay twice. |
| The page was closed during the payment           | Open Seatway again. It shows „Finishing your booking…” and completes the same booking. Do not pay again.                                                |
| „The server is not answering”                    | Wait a moment and press Try again. What you typed is kept.                                                                                              |
| „You already have this trip”                     | Open the existing booking, or choose Book anyway only if you really want a second ticket.                                                               |
| The name is refused                              | Type the name in letters only, for example Halina Kowalska.                                                                                             |

For project-specific setup and REST API information, see the version 4 README.
