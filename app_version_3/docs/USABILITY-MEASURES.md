# Usability measures and evaluation criteria

## Evaluation approach

These are proposed measures and pilot acceptance targets for version 3. They are not results of a
completed user study. Collect them with the tasks in [User test scenarios](./USER-TEST-SCENARIOS.md),
then report participant counts, method, raw totals and any exclusions alongside the results.

Run a moderated pilot with 5–8 representative participants, including older adults and people with
different levels of digital confidence. Use the same build, sample data and task wording for each
participant. Do not use real names, contact details or payment credentials.

## Measures

| Measure | How to record/calculate | Proposed criterion |
|---|---|---|
| Task completion | Fully completed tasks ÷ attempted tasks × 100. Report full, partial and failed tasks separately. | At least 80% overall full completion; 100% of participants understand that payment is simulated. |
| Critical-flow completion | Participants completing T1 and T4 without moderator directional help ÷ participants attempting the task × 100. | At least 80%; no participant is led to believe a real ticket was bought. |
| Time on task | Seconds from reading the task to its stated success endpoint. Report median and range; exclude moderator interruptions and explain exclusions. | Median search (T1) ≤ 90 seconds; median sample booking (T4) ≤ 4 minutes. |
| Assistance | Record the highest help level for each task (0–3) and how many tasks needed a hint. | At least 80% of core-flow completions require no directional help (help level 0 or 1). |
| User errors | Count avoidable wrong selections, invalid submissions, backtracking and recovery. Separate slips from app/system failures. | No unresolved critical error; at least 90% of recoverable errors corrected without moderator intervention. |
| Stop comprehension | In T2, verify the participant can identify safe time, onward train and an access fact. | At least 80% correctly identify the next train and one relevant access fact. |
| Action distinction | In T7/T8, check that removing a stop is not confused with cancelling the entire reservation. | 100% can explain which action keeps the main trip booked before confirming. |
| Confidence | After each task, ask “How confident are you that you completed this correctly?” on a 1 (not at all) to 5 (very) scale. | Mean confidence ≥ 4.0/5 for T1 and T4. |
| Ease rating | Ask “Overall, how easy was Seatway to use?” on a 1 (very difficult) to 5 (very easy) scale. | Mean ≥ 4.0/5; investigate every rating of 1 or 2. |
| SUS | Administer the standard 10-item SUS after task completion. Apply standard scoring and report the mean plus spread. | Mean ≥ 68/100 as a conventional benchmark; aim for ≥ 75/100 in a later iteration. |
| Accessibility checks | Keyboard-only complete the search-to-review path; inspect focus visibility, field error announcements, text enlargement, language state and layout at narrow viewport. Include participant assistive technology where available. | No keyboard trap or critical inaccessible control; primary flow remains usable at larger text and narrow viewport. |

### Help-level coding

- **0:** No help needed.
- **1:** Neutral encouragement only (for example, “What would you try next?”).
- **2:** Directional hint that suggests a control or step.
- **3:** Moderator demonstrates or takes over.

Treat a task as independent only at help level 0 or 1, and report the rule consistently.

## Reporting and prioritization

For each metric, include numerator/denominator and participant count (for example, `6/8 = 75%`),
not just a percentage. Report medians for task time, show ranges, and preserve representative
participant comments without names.

Prioritize fixes in this order:

1. Critical misunderstanding or irreversible action (especially simulated payment, trip cancellation,
   or the difference between removing a stop and cancelling a trip).
2. A task failure or inaccessible core control.
3. Repeated errors, wrong turns, or requests for help.
4. Slow tasks or low confidence.
5. Visual polish and individual preferences.

Because a 5–8 person pilot is small, use the criteria to identify usability issues and guide the next
iteration, not to claim statistical proof or broad population performance.
