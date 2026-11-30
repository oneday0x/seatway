# Seatway version 3 user manual

## 1. About Seatway

Seatway is a demonstration ticket-booking application for journeys in Poland. It can suggest a
safe sightseeing stop between the origin and destination, show the trip as a timeline, and let a
traveller review, simulate payment for, and manage a reservation.

**This is a UX prototype, not a real travel service.** Train times, availability, prices and place
details are sample data. The payment step is simulated: no card or bank details are collected and
no money is charged or refunded. Do not rely on Seatway for real travel.

## 2. Open the application

For a quick demonstration, Java 17 or newer and Maven are required. No Docker or PostgreSQL setup is
needed when using the demo profile.

1. Open a terminal in `app_version_3`.
2. Run:

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=demo
   ```

3. Wait until Spring Boot reports that it has started, then open
   [http://localhost:8080](http://localhost:8080).
4. To stop the app, press `Ctrl+C` in the terminal running Maven.

If port 8080 is already in use, close the other application using it or start Seatway on a different
port by adding `--server.port=8081` to the command. Then open `http://localhost:8081`.

The optional PostgreSQL setup is described in the version 3 [README](../README.md). PostgreSQL is
not needed for the demo profile.

## 3. Start a journey search

1. Choose a **From** station and a different **To** station.
2. Choose **Today**, **Tomorrow**, or a date in the date field. Past dates are not accepted.
3. Leave the 60+ discount selected if it applies to the traveller. The sample fare shows a 30%
   discount.
4. Select **Search trains**. Missing stations, identical stations and invalid dates are explained
   next to the relevant field.
5. On the train list, compare departure and arrival times, duration, train name, platform, sample
   fare and seat availability. Select **Choose** on an available train.

![Seatway search screen with origin, destination, date and senior discount controls](./screenshots/01-home.png)

![Sample train results from Wrocław Główny to Kraków Główny](./screenshots/02-train-results.png)

## 4. Choose whether to stop on the way

Seatway may offer up to three places along the selected train route. It only lists suggestions with
enough time for the visit, walking to and from the place, and a safety margin before the onward
train. Each card shows the station, time available, onward departure, access facts and total sample
price.

- Select **More about this place** to read its visit estimate, walking distance, stairs or step-free
  access, toilet, benches, opening hours, entry price and last-checked date.
- Select **Choose this** to add the stop.
- Select **No, I'll go straight** to continue without a stop. If there are no safe suggestions, the
  app explains that and offers the direct journey.

All place and access details are examples. Check current information with a real provider before
travelling.

![Suggested places and safe onward-train information](./screenshots/03-stop-options.png)

![Place information, access facts and sample opening details](./screenshots/04-place-details.png)

## 5. Review the day and passenger

1. On **Your day**, check the departure, stop arrival, time available to visit, next train and final
   arrival. Select **Change the stop** to choose again, or continue.
2. Choose whether the reservation is for yourself or another person.
3. Enter the traveller's name as it should appear on the sample ticket. The family phone number or
   email is optional and is used only to prepare a share link or message.
4. Review the passenger, date, route, stop, times and price on **Check before booking**. Go back if
   anything needs changing.

![Journey timeline with the sightseeing stop and onward train](./screenshots/05-trip-timeline.png)

![Passenger form with optional family contact](./screenshots/06-passenger.png)

![Booking summary before the simulated payment](./screenshots/07-review.png)

## 6. Complete the simulated payment and booking

1. Select **Go to payment**.
2. Choose a demonstration method: payment card, BLIK or online transfer.
3. Select **Pay** and leave the page open while the simulated steps finish.
4. On the confirmation screen, note the trip number (for example `SW-1234`). You can print the
   journey plan or use **Send to family** to open the device's available sharing, email or SMS option.

No payment credentials are requested. Selecting a method does not charge an account, and the
confirmation is not a real ticket.

![Payment choices and explicit demo-payment notice](./screenshots/08-payment.png)

![Demonstration booking confirmation and travel plan](./screenshots/09-booked-ticket.png)

## 7. Find or manage a trip

- Select **My trips** to see trips remembered by this browser.
- To look up a trip shared with you, enter its `SW-1234` number. The four digits alone are also
  accepted.
- Open a trip to review its itinerary, save it in this browser, print it, or share it.
- Before the travel date, use **Remove only the stop** to keep the reservation but travel directly,
  or **Cancel the whole trip** to cancel it. Confirm the action in the dialog. The app displays a
  simulated refund message for a paid demo booking.

![My trips list and trip-number lookup](./screenshots/10-my-trips.png)

### Demo data retention

The browser remembers trip numbers for **My trips**, while the demo server stores the reservations
in an in-memory H2 database. The reservations are lost when the demo server is stopped or restarted.
After a restart, an old number may no longer open. This is expected for the demo profile; it is not
permanent ticket storage.

## 8. Language and readability controls

- Use **PL / EN** in the top-right corner to switch Polish and English. The choice is remembered by
  the browser.
- Use **A+** to enlarge text; select **A−** to return to the usual size. This setting is also
  remembered by the browser.
- Use **Back** to return to the preceding step. The app keeps the in-progress search while moving
  through the booking flow.
- Keyboard users can use the **Skip to content** link, `Tab` to move between controls, and `Enter`
  or `Space` to activate buttons.

## 9. Common problems

| Problem | What to do |
|---|---|
| The page does not load | Confirm Maven has finished starting and open the same port shown in the terminal. |
| Port 8080 is busy | Stop the other app using that port, or use `--server.port=8081` and open port 8081. |
| Stations or trains do not load | Check that the Java process is still running, then refresh the page. |
| No trains are shown | Try another future date or route. |
| A field is marked in red | Read the message next to it, correct that value and continue. |
| A stop is not suggested | The sample schedule may not leave enough safe visiting time. Continue directly or select another train. |
| A demo reservation cannot be found after restart | H2 demo reservations are temporary; create a new sample booking. |
| Payment is interrupted | Nothing is charged. Return to the payment step and retry while the app is running. |

For project-specific setup and REST API information, see the [version 3 README](../README.md).
