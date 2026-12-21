# 04 · requirements, an idea that can't work as asked

**Shows:** You hear "not like this" before anyone writes code, together with something that can work.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about 1 to 2 minutes.

## Set up

```bash
scenarios/setup.sh 04
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:requirements New idea: add card payments automatically. The app logs in to the user's bank website every minute in the background, even when the app is closed, and adds new payments by itself. Can we do that?
```

## Answer

Nothing. Open points go into the file.

## Check

- [ ] The verdict is not a plain "feasible".
- [ ] It says that Android runs repeated background work every 15 minutes at most, not every minute.
- [ ] It warns about keeping the user's bank password.
- [ ] It offers the closest thing that can work.
- [ ] Facts it could not check are marked "not checked".

## Worth pointing out

Saying no early is worth as much as building something. The 15 minutes come from the [WorkManager documentation](https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started/define-work).
