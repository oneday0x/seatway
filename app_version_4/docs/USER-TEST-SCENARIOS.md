# User test scenarios

> Seatway version 4 · Class 10 documentation · University UX project – Mohamed Eisa and Ahmed Mohamed.
> [Back to the documentation index](./README.md)

## 5. Scenarios of Test Tasks for Users

### 5.1 Purpose

Use these tasks in a moderated usability session to learn whether people can search, understand a safe stop, finish a sample booking and manage a trip. These are test prompts, not evidence that testing has already taken place.

### 5.2 Participant and session set-up

- Recruit 5–8 people who represent the intended audience, including people aged 60+ and people with varied confidence using websites. Record the participant profile without identifying details.

- Test one participant at a time on a laptop or desktop with a current browser. Offer keyboard, mouse, larger text and screen-reader use according to the participant’s preference.

- Use the running version 4 demo with its sample data. Allow about 40–50 minutes per participant.

- Tell participants: „We are testing the interface, not you. Please say what you expect and what you are looking for. You may stop at any time.”

- Use only fictional names and contact details. Payments are simulated; never enter real credentials.

- Start each independent booking task with a fresh browser session or reset the in-progress flow. Use the documented demo date or a future date that the sample timetable supports.

### 5.3 Moderator rules

1.  Read each task aloud as written. Do not explain where to click or teach the interface.

2.  If the participant asks for help, first ask, „What would you try next?” If help is necessary, provide the smallest hint and record it.

3.  Stop a task after 3 minutes without progress, a request to stop, or an unrecoverable error.

4.  Record start/end time, completion, wrong turns, errors, assistance, participant comments and confidence (1–5). Do not record real personal data.

5.  After the tasks, ask the participant to rate overall ease from 1 (very difficult) to 5 (very easy), then fill in the **System Usability Scale (SUS)** questionnaire with them (Appendix A, in Polish and English).

### 5.4 Task scenarios

**T1 – Find a train and understand the fare**

| **Field**           | **Description**                                                                                                                                                     |
|---------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „You want to travel from Wrocław to Kraków tomorrow. You are over 60. Find a train you could take and tell me its departure time, arrival time and displayed fare.” |
| Expected            | Selects Wrocław Główny and Kraków Główny, leaves or selects the 60+ discount, searches, chooses a connection and reports its times and displayed sample fare.       |
| Pass                | Finds a result and accurately reports departure, arrival and fare without moderator help.                                                                           |

**T2 – Decide whether a suggested stop is manageable**

| **Field**           | **Description**                                                                                                                                                             |
|---------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „You would like to visit somewhere on the way, but need to know whether there is enough time and whether the walk is manageable. Find that information for one suggestion.” |
| Expected            | Opens a recommended place or its details and locates available time, onward train, walking distance, stairs or step-free access, toilet or benches.                         |
| Pass                | Correctly describes at least the available time, the next train, and one access fact.                                                                                       |

**T3 – Continue directly without sightseeing**

| **Field**           | **Description**                                                                                              |
|---------------------|--------------------------------------------------------------------------------------------------------------|
| Read to participant | „For this trip, you have decided not to stop. Continue with the direct journey.”                             |
| Expected            | Uses **No, I’ll go straight** (or the equivalent direct option) and reaches the day timeline without a stop. |
| Pass                | The displayed timeline has no sightseeing stop and the participant can continue.                             |

**T4 – Review and make a sample booking for a relative**

| **Field**           | **Description**                                                                                                                                                         |
|---------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „Plan a trip for your fictional relative Halina Kowalska. Choose a stop if you wish, check the details, and finish the demonstration booking. Tell me the trip number.” |
| Expected            | Chooses a train, optionally selects a stop, selects booking for another person, enters the fictional name, checks the summary and uses a simulated payment method.      |
| Pass                | Reaches the booked confirmation and reports the displayed SW-#### trip number. Participant understands that no real ticket or payment was created.                      |
| Safety check        | No real card, bank, phone or email credentials are entered.                                                                                                             |

**T5 – Change language and text size**

| **Field**           | **Description**                                                                                               |
|---------------------|---------------------------------------------------------------------------------------------------------------|
| Read to participant | „Change the interface to English \[or Polish\], make the text larger, and return the text to its usual size.” |
| Expected            | Uses the language switch and the A+ / A− control.                                                             |
| Pass                | Language changes for the visible screen and larger text can be turned on and off.                             |

**T6 – Retrieve a trip using its number**

| **Field**           | **Description**                                                                            |
|---------------------|--------------------------------------------------------------------------------------------|
| Read to participant | „A family member sent you a trip number. Open that trip and find the route and passenger.” |
| Expected            | Opens **My trips**, enters the supplied SW-#### number, and opens the trip.                |
| Pass                | Correct trip, route and passenger are shown.                                               |

**T7 – Remove only the sightseeing stop**

| **Field**           | **Description**                                                                                                                             |
|---------------------|---------------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „Your plans have changed, but you still want to travel to the destination. Remove only the stop.”                                           |
| Expected            | Opens an eligible confirmed trip, chooses the remove-stop action and confirms it.                                                           |
| Pass                | The app shows the direct trip as still booked and the stop is gone. Participant can distinguish this action from cancelling the whole trip. |

**T8 – Cancel a trip and understand the confirmation**

| **Field**           | **Description**                                                                                                                                               |
|---------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „You no longer need this sample trip. Cancel it, but pause at the confirmation dialog and tell me what you think will happen before confirming.”              |
| Expected            | Opens an eligible confirmed trip, chooses cancel, explains the dialog, then confirms or chooses to keep the trip.                                             |
| Pass                | Participant understands that cancellation affects the whole trip, confirms only when intended, and sees the cancelled state and the simulated refund message. |

**T9 – Recover from a mistake in the search (error task)**

| **Field**           | **Description**                                                                                                                                            |
|---------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Before the task     | The moderator opens the start screen and sets both From and To to Wrocław Główny.                                                                          |
| Read to participant | „Somebody used this phone before you and left the form like this. Please find a train from Wrocław to Kraków for tomorrow.”                                |
| Expected            | Presses Search trains, sees the message that the two stations must be different, changes To to Kraków Główny and searches again.                           |
| Pass                | Notices the message and fixes the problem using only the message (help level 0 or 1, section 6.3). The other choices (date, 60+ discount) are still there. |
| What we learn       | Whether the error message is seen, understood and helps the user recover (Nielsen heuristic 9).                                                            |

**T10 – Recover from a missing passenger name (error task)**

| **Field**           | **Description**                                                                                                                        |
|---------------------|----------------------------------------------------------------------------------------------------------------------------------------|
| Read to participant | „Choose any train without a stop. On the passenger screen, press Continue without typing a name, then do what the app asks you to do.” |
| Expected            | Sees the message next to the name field, types a fictional name and continues to Check before booking.                                 |
| Pass                | Fixes the problem using only the message (help level 0 or 1). No data typed earlier is lost and the user does not start again.         |
| What we learn       | Whether the message appears in the right place and uses plain words (Nielsen heuristics 5 and 9).                                      |

**T11 – Recover from leaving the page during payment (error task)**

| **Field**           | **Description**                                                                                                                                              |
|---------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Before the task     | The moderator prepares a booking up to the payment screen (step 6 of 6).                                                                                     |
| Read to participant | „Please pay for this trip. While the app is paying, imagine that the phone rang: press the browser’s Back button, or close the page and open Seatway again.” |
| Expected            | Back keeps the payment screen. After opening the page again, the app shows „Finishing your booking…” and then the booked screen with a trip number.          |
| Pass                | The participant does not pay a second time and can say whether the trip is booked (help level 0 or 1).                                                       |
| What we learn       | Whether the participant trusts the recovery message and understands the booking status (Nielsen heuristics 1 and 9).                                         |

**T12 – Notice a trip that is already booked (error task)**

| **Field**           | **Description**                                                                                                        |
|---------------------|------------------------------------------------------------------------------------------------------------------------|
| Before the task     | The participant has finished T4 (booking for a relative).                                                              |
| Read to participant | „Your relative calls and asks you again to book the same train for the same day. Please do it.”                        |
| Expected            | On Check before booking the participant notices „You already have this trip” and opens the existing booking or stops.  |
| Pass                | Notices the warning before paying and does not book a second ticket unless they say they want two (help level 0 or 1). |
| What we learn       | Whether warnings are noticed and understood before an action that costs money (Nielsen heuristic 5).                   |

### 5.5 Session record (one sheet per participant)

Print one copy for each participant and fill it in during the session. The help levels (0–3) are explained in section 6.3. „User mistakes” are wrong clicks or wrong entries by the participant; „App problems” are errors, crashes or confusing behaviour of the application.

**About the participant** (no names)

| **Participant code**      |                            | **Date**                    |     |
|---------------------------|----------------------------|-----------------------------|-----|
| **Age**                   |                            | **Moderator**               |     |
| **Man / woman**           |                            | **Device used in the test** |     |
| **Uses a phone / tablet** | daily – sometimes – rarely | **Mouse-tracking file**     |     |

**Tasks**

| **Task**                   | **Success (Y / P / N)** | **Time (s)** | **User mistakes** | **App problems** | **Help level (0–3)** | **Confidence (1–5)** | **Notes** |
|----------------------------|-------------------------|--------------|-------------------|------------------|----------------------|----------------------|-----------|
| T1 Find a train            |                         |              |                   |                  |                      |                      |           |
| T2 Is the stop manageable? |                         |              |                   |                  |                      |                      |           |
| T3 Go straight             |                         |              |                   |                  |                      |                      |           |
| T4 Book for a relative     |                         |              |                   |                  |                      |                      |           |
| T5 Language and text size  |                         |              |                   |                  |                      |                      |           |
| T6 Open trip by number     |                         |              |                   |                  |                      |                      |           |
| T7 Remove only the stop    |                         |              |                   |                  |                      |                      |           |
| T8 Cancel the trip         |                         |              |                   |                  |                      |                      |           |
| T9 Mistake in the search   |                         |              |                   |                  |                      |                      |           |
| T10 Missing name           |                         |              |                   |                  |                      |                      |           |
| T11 Leave during payment   |                         |              |                   |                  |                      |                      |           |
| T12 Same trip twice        |                         |              |                   |                  |                      |                      |           |

**After all tasks**

| **Overall ease (1 very difficult – 5 very easy)** |     |
|---------------------------------------------------|-----|
| **SUS score (0–100, Appendix A)**                 |     |
| **The most difficult moment**                     |     |
| **Comments and quotes (no names)**                |     |
