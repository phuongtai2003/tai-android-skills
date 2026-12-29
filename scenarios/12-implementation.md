# 12 · implementation

**Shows:** The approved plan becomes code and tests that look like the rest of the project.  
**Starts from:** [11](11-planning.md), so there is an approved plan.  
**Took us:** about 5 minutes.

## Set up

```bash
scenarios/setup.sh 12
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:implementation The plan for expense-export is approved, go build it.
```

## Answer

Nothing, unless it finds a big problem with the plan.

## Check

- [ ] Steps in `plan.md` are ticked one by one.
- [ ] New code follows the rules from scenario 01: one `StateFlow` per screen, no `LiveData`, test names as sentences.
- [ ] `./gradlew testDebugUnitTest` passes.
- [ ] The reply names what differs from the plan, and the plan says what was really built.
- [ ] Without a device, the step with the UI tests stays unticked and says why.

## Worth pointing out

Start the app and export a month. Then stop the session halfway in another try and say "continue": it picks up at the first unticked step.
