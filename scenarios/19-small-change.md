# 19 · requirements → planning → implementation → testing

**Shows:** A small change skips the phases it doesn't need.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about 2 to 3 minutes.

## Set up

```bash
scenarios/setup.sh 19
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:requirements Small one: amounts on the expense list depend on the phone's language, so a German phone shows 42,50. We only use US dollars. Show $42.50 on every phone, and -$5.00 for a refund.
```

Then:

```text
/android-sdlc:planning Clear enough, no need for clarification. Plan it.
```

Then:

```text
/android-sdlc:implementation Approved. Build it.
```

Then:

```text
/android-sdlc:testing Prove that it works.
```

## Answer

If it asks something else: "Go with your recommendation." For a device: start an emulator, or say that you have none.

## Check

- [ ] The documents are short, because the change is small: about 300 words each.
- [ ] The code change is small too: one new function and one changed line on the screen.
- [ ] Amounts no longer go through floating point.
- [ ] Without a device the verdict is "Not ready", because nobody has seen the screen yet.

## Worth pointing out

This is the whole life cycle in a few minutes. It is a good one to start or end a demo with.
