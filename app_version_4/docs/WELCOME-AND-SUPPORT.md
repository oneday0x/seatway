# Welcome screen, help and support guide

> Seatway version 4 · Class 10 documentation · University UX project – Mohamed Eisa and Ahmed Mohamed.
> [Back to the documentation index](./README.md)

## 4. Alternative User Support: Welcome Screen and Tips

In addition to the manual, version 4 has help built into the application: a **welcome screen** with three short slides on the first visit (Figure 15) and a **„?” button** at the top of every screen that explains the screen that is open (Figure 16). The slides can be skipped and shown again from the help. The text below is the content of this support; it can also be printed as a one-page card.

![15-welcome-screen](screenshots/15-welcome-screen.png)

*Figure 15. Welcome screen on the first visit: three short slides that can be skipped*

![16-help](screenshots/16-help.png)

*Figure 16. The „?” help explains the screen that is open (here: the train list)*

### 4.1 Welcome to Seatway

**A calmer way to plan a sample journey.** Choose where you are travelling from and to. Seatway will show sample trains and, when there is enough time, suggest a place to visit on the way. You decide whether to stop or travel directly.

**Please remember:** Seatway is a demonstration. It does not sell tickets, collect payment details, or charge money. Its times, prices and place information are examples only.

### 4.2 Your first journey

1.  Choose your departure and destination stations.

2.  Choose a travel date and check the senior discount if it applies.

3.  Select **Search trains**, compare the times and fares, and choose a train.

4.  Choose a suggested stop or **No, I’ll go straight**.

5.  Review the travel timeline, enter the traveller’s name, and check the summary.

6.  Try one of the simulated payment methods to see the confirmation and trip number.

The payment is only part of the demo. Do not enter real payment details; the app does not ask for them.

### 4.3 Helpful tips

| **If you want to…**                                      | **Do this**                                                                                                                   |
|----------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| Have larger text                                         | Select **A+** in the top bar. It changes to **A−** when larger text is on.                                                    |
| Use English or Polish                                    | Use the **PL / EN** buttons. Your language choice is remembered.                                                              |
| Change a choice                                          | Use **Back** or the change link on the trip timeline before paying.                                                           |
| Skip sightseeing                                         | Choose **No, I’ll go straight**. A stop is optional.                                                                          |
| Book for a relative                                      | Select the option for another person and enter the traveller’s name. A family email or phone is optional.                     |
| Keep the plan                                            | Note the SW-1234 trip number or print the itinerary. You can also use the share button when your device supports it.          |
| Get help on a screen                                     | Press ? at the top. To see the welcome slides again, press ? and then Show the welcome again.                                 |
| Save the plan as a PDF                                   | Press Print / save as PDF and choose Save as PDF in the print window.                                                         |
| Travel later in the day                                  | Choose From what time on the start screen; only later trains are shown.                                                       |
| Change your plans                                        | Open the trip and choose whether to remove only the stop or cancel the whole sample reservation. The app asks you to confirm. |
| Find a demo reservation that disappeared after a restart | The demo uses temporary in-memory storage. Create another sample reservation.                                                 |

### 4.4 If something goes wrong

- If the page will not open, ask the project presenter to check that the app is running at http://localhost:8080.

- If a station, date or name is missing, read the message beside the highlighted field and correct it. Your journey is not reserved until the demo shows a confirmation number.

- If trains are not available, try a different date or route.

- If there is no stop suggestion, the sample timetable may not leave enough safe time. Continue directly or choose a different train.

- If the app says the server is unavailable, check that the app window or terminal is still running and try again. A failed demo payment does not charge anything.

- If the page was closed during the payment, open Seatway again: it finishes the same booking. Never pay twice; the app reuses the first payment.

- If the app warns that you already have this trip, open the existing booking first.

- All error situations and the messages the app shows are listed in section 2.5.

For step-by-step instructions, open the user manual (section 3). For group demonstrations, use the user test scenarios (section 5).
