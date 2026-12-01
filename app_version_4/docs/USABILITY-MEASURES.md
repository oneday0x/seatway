# Usability measures and evaluation criteria

> Seatway version 4 · Class 10 documentation · University UX project – Mohamed Eisa and Ahmed Mohamed.
> [Back to the documentation index](./README.md)

## 6. Usability Measures and Evaluation Criteria

### 6.1 Evaluation approach

These are proposed measures and pilot acceptance targets for the version used in the tests. They are **not results of a completed user study**. Collect them with the tasks in section 5 and the record sheet in section 5.5, then report participant counts, method, raw totals and any exclusions alongside the results.

Run a moderated pilot with 5–8 representative participants, including older adults (60+) and people with different levels of digital confidence. Use the same build, sample data and task wording for each participant. Do not use real names, contact details or payment credentials.

The measures follow the usability standard **ISO 9241-11**, which looks at three questions: **Can people do it?** (effectiveness), **How fast and with how much help?** (efficiency) and **Do they like it?** (satisfaction). Because class 12 requires tracking of mouse movements, a fourth group lists what the mouse-tracking recording should measure.

### 6.2 Measures

| **Measure**                                          | **How to record / calculate**                                                                                                                                                                                                                                                                                                            | **Proposed criterion**                                                                                                                          |
|------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------|
| **A. Can people do it? (effectiveness)**             |                                                                                                                                                                                                                                                                                                                                          |                                                                                                                                                 |
| **Task completion**                                  | Fully completed tasks ÷ attempted tasks × 100. Report full, partial and failed tasks separately.                                                                                                                                                                                                                                         | At least 80% overall full completion.                                                                                                           |
| **Critical-flow completion**                         | Participants completing T1 and T4 without directional help (level 0 or 1) ÷ participants attempting × 100.                                                                                                                                                                                                                               | At least 80%; no participant believes a real ticket was bought or real money was paid.                                                          |
| **Stop comprehension**                               | In T2, check that the participant can name the available time, the next train and one access fact.                                                                                                                                                                                                                                       | At least 80% name the next train and one access fact.                                                                                           |
| **Action distinction**                               | In T7 and T8, check that removing a stop is not confused with cancelling the whole trip.                                                                                                                                                                                                                                                 | 100% can explain which action keeps the trip booked before confirming.                                                                          |
| **Error recovery**                                   | In T9–T12, record whether the participant (a) notices the message, (b) can say what it asks, (c) fixes the problem without help. Count also any other error message met during T1–T8.                                                                                                                                                    | At least 80% fix the problem using the message alone (help level 0 or 1); no data typed earlier is lost.                                        |
| **B. How fast and with how much help? (efficiency)** |                                                                                                                                                                                                                                                                                                                                          |                                                                                                                                                 |
| **Time on task**                                     | Seconds from reading the task to its success endpoint. Report median and range; exclude moderator interruptions. Reference: the class 8 KLM model predicted about 34 s for an expert to book a trip (Task A, version 1.1). First-time older users read and decide more slowly, so a target of about 3–5 times the KLM time is realistic. | Median search (T1) ≤ 90 s; median booking with payment (T4) ≤ 4 min.                                                                            |
| **Assistance**                                       | Highest help level for each task (0–3, section 6.3) and the number of tasks that needed a hint.                                                                                                                                                                                                                                          | At least 80% of core-flow completions need no directional help (level 0 or 1).                                                                  |
| **User mistakes and app problems**                   | Count wrong selections, invalid entries and backtracking (user mistakes) separately from errors, crashes or confusing behaviour of the app (app problems).                                                                                                                                                                               | No unresolved critical error; at least 90% of recoverable mistakes are corrected without the moderator; every app problem is listed for fixing. |
| **C. Do they like it? (satisfaction)**               |                                                                                                                                                                                                                                                                                                                                          |                                                                                                                                                 |
| **Confidence**                                       | After each task: „How confident are you that you did this correctly?” 1 (not at all) – 5 (very).                                                                                                                                                                                                                                         | Mean ≥ 4.0 for T1 and T4.                                                                                                                       |
| **Ease rating**                                      | After all tasks: „Overall, how easy was Seatway to use?” 1 (very difficult) – 5 (very easy).                                                                                                                                                                                                                                             | Mean ≥ 4.0; look into every rating of 1 or 2.                                                                                                   |
| **SUS**                                              | The 10-question System Usability Scale after the tasks (Appendix A, Polish and English), scored with the standard rule.                                                                                                                                                                                                                  | Mean ≥ 68/100 (the usual benchmark); aim for ≥ 75 in a later version.                                                                           |
| **D. Mouse tracking (prepared for class 12)**        |                                                                                                                                                                                                                                                                                                                                          |                                                                                                                                                 |
| **Click map**                                        | A heatmap of all clicks for each screen.                                                                                                                                                                                                                                                                                                 | Most clicks land on the intended button; any area with many clicks and no button is listed as a problem.                                        |
| **Clicks on non-clickable elements**                 | Clicks on text, pictures or empty areas that do nothing.                                                                                                                                                                                                                                                                                 | At most 2 per task on average.                                                                                                                  |
| **Hesitation**                                       | Time from the screen appearing to the first click, and pauses longer than 5 s.                                                                                                                                                                                                                                                           | Screens where the median first click takes longer than 10 s are reviewed.                                                                       |
| **Expert check (not a user measure)**                |                                                                                                                                                                                                                                                                                                                                          |                                                                                                                                                 |
| **Accessibility checks**                             | Keyboard-only path from search to review; focus visibility, error announcements, larger text, language state and narrow screen.                                                                                                                                                                                                          | No keyboard trap or critical inaccessible control; the main flow works with larger text and on a phone.                                         |

### 6.3 Help-level coding

| **Level** | **Meaning**                                                           |
|-----------|-----------------------------------------------------------------------|
| 0         | No help needed.                                                       |
| 1         | Neutral encouragement only (for example, „What would you try next?”). |
| 2         | Directional hint that suggests a control or step.                     |
| 3         | Moderator demonstrates or takes over.                                 |

Treat a task as independent only at help level 0 or 1, and report the rule consistently.

### 6.4 Reporting and prioritisation

For each metric, include numerator/denominator and participant count (for example, 6/8 = 75%), not just a percentage. Report medians for task time, show ranges, and preserve representative participant comments without names.

Prioritise fixes in this order:

1.  Critical misunderstanding or irreversible action (especially simulated payment, trip cancellation, or the difference between removing a stop and cancelling a trip).

2.  A task failure or inaccessible core control.

3.  Repeated errors, wrong turns, or requests for help.

4.  Slow tasks or low confidence.

5.  Visual polish and individual preferences.

For each problem found, also name the related **Nielsen heuristic** (for example, 1 Visibility of system status, 5 Error prevention, 9 Help users recognise, diagnose and recover from errors). The class 12 report must refer to Nielsen's 10 heuristics.

Because a 5–8 person pilot is small, use the criteria to identify usability issues and guide the next iteration, not to claim statistical proof or broad population performance.

## Appendix A. System Usability Scale (SUS) questionnaire

Read each statement and circle one number. **1 = Strongly disagree / Zdecydowanie się nie zgadzam**, 5 = Strongly agree / Zdecydowanie się zgadzam. Answer quickly; do not think too long about one statement. (Statements from Brooke, 1996, with „system” replaced by „app”; the Polish wording is the team's translation.)

| **No.** | **Statement (English)**                                                                 | **Stwierdzenie (polski)**                                                                         | **1 2 3 4 5** |
|---------|-----------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------|---------------|
| **1**   | I think that I would like to use this app frequently.                                   | Myślę, że chciał(a)bym często korzystać z tej aplikacji.                                          | 1 2 3 4 5     |
| **2**   | I found the app unnecessarily complex.                                                  | Aplikacja jest niepotrzebnie skomplikowana.                                                       | 1 2 3 4 5     |
| **3**   | I thought the app was easy to use.                                                      | Aplikacja była łatwa w użyciu.                                                                    | 1 2 3 4 5     |
| **4**   | I think that I would need the support of a technical person to be able to use this app. | Myślę, że potrzebował(a)bym pomocy osoby znającej się na technice, aby korzystać z tej aplikacji. | 1 2 3 4 5     |
| **5**   | I found the various functions in this app were well integrated.                         | Różne funkcje aplikacji dobrze ze sobą współgrają.                                                | 1 2 3 4 5     |
| **6**   | I thought there was too much inconsistency in this app.                                 | W aplikacji jest zbyt wiele niespójności.                                                         | 1 2 3 4 5     |
| **7**   | I would imagine that most people would learn to use this app very quickly.              | Myślę, że większość ludzi bardzo szybko nauczy się korzystać z tej aplikacji.                     | 1 2 3 4 5     |
| **8**   | I found the app very cumbersome to use.                                                 | Korzystanie z aplikacji było bardzo uciążliwe.                                                    | 1 2 3 4 5     |
| **9**   | I felt very confident using the app.                                                    | Czułem/Czułam się bardzo pewnie, korzystając z aplikacji.                                         | 1 2 3 4 5     |
| **10**  | I needed to learn a lot of things before I could get going with this app.               | Musiałem/Musiałam nauczyć się wielu rzeczy, zanim zacząłem/zaczęłam korzystać z aplikacji.        | 1 2 3 4 5     |

**How to score.** For the odd statements (1, 3, 5, 7, 9) subtract 1 from the answer. For the even statements (2, 4, 6, 8, 10) subtract the answer from 5. Add the ten results and multiply the sum by 2.5. The result is a score from 0 to 100.

**Example.** Answers 4, 2, 5, 1, 4, 2, 4, 2, 5, 1 → odd: 3 + 4 + 3 + 3 + 4 = 17; even: 3 + 4 + 3 + 3 + 4 = 17; (17 + 17) × 2.5 = **85**.

**Reading the score.** 68 is the usual average; below 68 means usability needs work, 80 or more is good. Our target is ≥ 68 now and ≥ 75 in a later version (section 6.2).

Reference: Brooke, J. (1996). SUS: A „quick and dirty” usability scale. In P. W. Jordan et al. (Eds.), Usability Evaluation in Industry (pp. 189–194). Taylor & Francis.
