# Seatway version 3 user test scenarios

## Purpose

Use these tasks in a moderated usability session to learn whether people can search, understand a
safe stop, finish a sample booking and manage a trip. These are test prompts, not evidence that
testing has already taken place.

## Participant and session setup

- Recruit 5–8 people who represent the intended audience, including people aged 60+ and people with
  varied confidence using websites. Record the participant profile without identifying details.
- Test one participant at a time on a laptop or desktop with a current browser. Offer keyboard,
  mouse, larger text and screen-reader use according to the participant's preference.
- Use the running version 3 demo with its sample data. Allow about 30–40 minutes per participant.
- Tell participants: “We are testing the interface, not you. Please say what you expect and what you
  are looking for. You may stop at any time.”
- Use only fictional names and contact details. Payments are simulated; never enter real
  credentials.
- Start each independent booking task with a fresh browser session or reset the in-progress flow.
  Use the documented demo date / a future date that the sample timetable supports.

## Moderator rules

1. Read each task aloud as written. Do not explain where to click or teach the interface.
2. If the participant asks for help, first ask, “What would you try next?” If help is necessary,
   provide the smallest hint and record it.
3. Stop a task after 3 minutes without progress, a request to stop, or an unrecoverable error.
4. Record start/end time, completion, wrong turns, errors, assistance, participant comments and
   confidence (1–5). Do not record real personal data.
5. After the tasks, ask the participant to rate overall ease from 1 (very difficult) to 5 (very
   easy), then administer the standard 10-question System Usability Scale (SUS) if a comparable
   score is needed.

## Scenarios

### T1 — Find a train and understand the fare

**Read to participant:** “You want to travel from Wrocław to Kraków tomorrow. You are over 60.
Find a train you could take and tell me its departure time, arrival time and displayed fare.”

**Expected:** Selects Wrocław Główny and Kraków Główny, leaves/selects the 60+ discount, searches,
chooses a connection and reports its times and displayed sample fare.

**Pass:** Finds a result and accurately reports departure, arrival and fare without moderator help.

### T2 — Decide whether a suggested stop is manageable

**Read to participant:** “You would like to visit somewhere on the way, but need to know whether
there is enough time and whether the walk is manageable. Find that information for one suggestion.”

**Expected:** Opens a recommended place or its details and locates available time, onward train,
walking distance, stairs/step-free access, toilet or benches.

**Pass:** Correctly describes at least the available time, the next train, and one access fact.

### T3 — Continue directly without sightseeing

**Read to participant:** “For this trip, you have decided not to stop. Continue with the direct
journey.”

**Expected:** Uses **No, I'll go straight** (or the equivalent direct option) and reaches the day
timeline without a stop.

**Pass:** The displayed timeline has no sightseeing stop and the participant can continue.

### T4 — Review and make a sample booking for a relative

**Read to participant:** “Plan a trip for your fictional relative Halina Kowalska. Choose a stop if
you wish, check the details, and finish the demonstration booking. Tell me the trip number.”

**Expected:** Chooses a train, optionally selects a stop, selects booking for another person, enters
the fictional name, checks the summary and uses a simulated payment method.

**Pass:** Reaches the booked confirmation and reports the displayed `SW-####` trip number. Participant
understands that no real ticket or payment was created.

**Safety check:** No real card, bank, phone or email credentials are entered.

### T5 — Change language and text size

**Read to participant:** “Change the interface to English [or Polish], make the text larger, and
return the text to its usual size.”

**Expected:** Uses the language switch and A+/A− control.

**Pass:** Language changes for the visible screen and larger text can be turned on and off.

### T6 — Retrieve a trip using its number

**Read to participant:** “A family member sent you a trip number. Open that trip and find the route
and passenger.”

**Expected:** Opens **My trips**, enters the supplied `SW-####` number, and opens the trip.

**Pass:** Correct trip, route and passenger are shown.

### T7 — Remove only the sightseeing stop

**Read to participant:** “Your plans have changed, but you still want to travel to the destination.
Remove only the stop.”

**Expected:** Opens an eligible confirmed trip, chooses the remove-stop action and confirms it.

**Pass:** The app shows the direct trip as still booked and the stop is gone. Participant can
distinguish this action from cancelling the whole trip.

### T8 — Cancel a trip and understand the confirmation

**Read to participant:** “You no longer need this sample trip. Cancel it, but pause at the
confirmation dialog and tell me what you think will happen before confirming.”

**Expected:** Opens an eligible confirmed trip, chooses cancel, explains the dialog, then confirms
or chooses to keep the trip.

**Pass:** Participant understands that cancellation affects the whole trip, confirms only when
intended, and sees the cancelled state / simulated refund message.

## Session record

| Participant ID | Task | Success (Y/partial/N) | Time | Errors / wrong turns | Help level (0–3) | Confidence (1–5) | Notes |
|---|---|---|---|---|---|---|---|
|  |  |  |  |  |  |  |  |

Help level: 0 = none; 1 = neutral prompt; 2 = directional hint; 3 = moderator demonstrates.

Use the [usability measures](./USABILITY-MEASURES.md) to score sessions and compare results with
the proposed criteria.
