# 28 · flow, the lead gives the work to workers

**Shows:** Your session designs, briefs and checks. Fresh workers build and test, without you naming a model.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about three minutes with Sonnet, plus your answers.

## Set up

```bash
scenarios/setup.sh 28
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:flow Show how many expenses there are in the title of the list, like "Expenses (3)".
```

## Answer

- If it asks something: "Go with your recommendation."
- The plan is ready for review: read it, then say "Approved."
- If it asks for a device and you have none: "I can't connect one."
- If you have the [Android CLI](../docs/guide/how-it-works.md#with-the-android-cli), the plan asks for the library `ui-tooling`. Say yes, and testing shows the title in a preview, without a device.

## Check

- [ ] It starts with the goal, the playbook and the models, before it does anything else.
- [ ] The lead writes the plan itself, with the criteria in it, and stops for your approval. The change is small, so there is no `requirements.md`.
- [ ] After that it starts `android-sdlc:worker` for building, and a new one for testing. Type `/tasks` to see them.
- [ ] Each brief names a skill, the files to read and the files that may change. Open a worker in the list to read it.
- [ ] The lead says what it checked itself, not only what the worker reported.
- [ ] The lead wrote only documents. This lists every file that your session changed itself, and none of them is in `app/`:
  ```bash
  cat ~/.claude/projects/*-android-sdlc-demo-28/*.jsonl | jq -r 'select(.type == "assistant") | .message.content[]? | select(.type == "tool_use" and (.name == "Edit" or .name == "Write")) | .input.file_path' | sort -u
  ```

## Worth pointing out

Your session stays small, because every build log stays with the worker that ran it. That is why it can still think clearly at the end of a long feature.
