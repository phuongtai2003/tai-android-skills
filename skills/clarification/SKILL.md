---
name: clarification
description: Find the holes in an Android feature's requirements and close them with the developer, one short round of questions at a time, until everyone agrees on what will be built. Use after requirements are drafted, or when the developer asks what is missing, unclear or risky in a feature, wants improvements suggested, or wants to be asked questions about it.
argument-hint: "[feature name]"
---

# Clarification

## Purpose

Find what is missing, unclear or contradictory in a feature, and settle it with the developer. A question now is much cheaper than a rewrite later.

## End goals

The same `docs/features/<feature>/requirements.md`, updated:

- No open question is left that would change what we build.
- Every answer is recorded under "Decisions".
- The status is `Clarified`.

## How to do it

1. **Read** `requirements.md` and the code it touches. If there is no such file, run the `requirements` phase first.
2. **Look for holes.** Start with "Open questions" in the file, then use the checklist below. Also look for criteria that contradict each other, and for steps that nobody described.
3. **Answer what you can yourself.** If the code, the docs or a project rule has the answer, use it, and tell the developer so they can overrule it. Anything that is a choice, even a small one, is theirs to make.
4. **Ask a short round of up to four numbered questions,** then wait. Start with the ones that change the most and leave the rest for the next round. For each question:
   - say why it matters in one line
   - offer two or three options, and recommend one
5. **Update the file straight away.** Change the flow and acceptance criteria to match the answers, move each answered question to "Decisions", and note who or what decided it. Keep existing AC numbers, and give new criteria new numbers. If an answer changes an earlier decision, edit that decision so the file never says two things.
6. **Go again.** New answers often open new holes. Repeat steps 2 to 5.
7. **Stop** when the questions left would not change what gets built, or when the developer says it is enough. Move what is left to "Assumptions" and set the status to `Clarified`. Until then it stays `Draft`.

**Suggest improvements too**, in the same message but apart from the questions. Say what the user gains and what it costs. Add one only when the developer says yes. Put rejected ones in "Out of scope" so nobody raises them again.

## Checklist

| Area | Ask yourself |
|---|---|
| Business | Who may use it? What are the limits and rules? How do we measure success? |
| Flow | How does the user get in and out? Back button, cancel, deep link, notification? |
| States | Loading, empty, partial, error, success: what does the user see in each? |
| Network | Offline, slow, timeout, failure halfway through. Retry? Double tap? |
| Data | Where is it stored, for how long, and which copy wins? Do old app versions still work? |
| Lifecycle | Rotation, app in background, app killed by the system: what must survive? |
| Permissions | Denied, denied forever, taken away later? |
| Security | Personal data, money, login expiry. What must never be logged? |
| Backend | Is the API ready? What are the error codes and limits? |
| Reach | Languages, text size, screen reader, tablets, dark mode? |
| Release | Feature flag, gradual rollout, analytics, way to turn it off? |

Skip the rows that don't matter for this feature. Asking about everything hides the questions that count.

## A good question

> **What happens to a half-finished export when the app is killed?**
> It decides whether we need background work.
> 1. Start over next time (recommended: exports take under five seconds)
> 2. Continue in the background and notify the user

## When finished

Summarize what changed since the draft and list the decisions. The next phase is `design` if the feature has new UI, `splitting` if it is big, otherwise `planning`.
