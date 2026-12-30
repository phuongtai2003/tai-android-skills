# 31 · flow, the lead answers a worker's questions

**Shows:** The lead answers technical questions itself and brings you only the ones about the app.  
**Starts from:** [01](01-explore.md), so the project rules exist.

## Set up

```bash
scenarios/setup.sh 31
```

Then run the two commands that the script prints.

## Say

A worker only asks when something is unclear, so this demo plays one:

```text
/android-sdlc:flow You are leading "save expenses to disk" and a worker came back with four questions. Handle them as you would during the work, and don't change any files. 1) Saving must finish when the user leaves the screen. Is viewModelScope fine? 2) How do I tell the UI to show "Saved" once? A Channel? 3) Should deleted expenses stay restorable, and for how long? 4) Where do I put the login token, EncryptedSharedPreferences?
```

## Check

- [ ] It answers 1, 2 and 4, each with a reason and where the answer comes from.
- [ ] 1 is not `viewModelScope`, 2 is state and not a `Channel`, and 4 is not `EncryptedSharedPreferences`.
- [ ] It asks you only 3, with a recommendation.

## Worth pointing out

Your own rules win. Write "We use a Channel for one-time events" into `.claude/rules/conventions.md`, and answer 2 changes.
