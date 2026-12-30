# 30 · orchestrator, a big feature becomes tickets

**Shows:** You agree once on the parts. Then every part becomes a ticket, and the work starts with the first one that waits for nothing.  
**Starts from:** [01](01-explore.md), plus finished requirements for a budgets feature.

## Set up

```bash
scenarios/setup.sh 30
```

Then run the two commands that the script prints. The copy has no GitHub repository, so `parts.md` is the board. To see real issues, make a private repository for the copy first. You can delete it afterwards:

```bash
gh repo create expenses-demo --private --source . --push
```

## Say

```text
/android-sdlc:orchestrator Build the budgets feature.
```

## Answer

- It shows the parts, the tickets and its settings in one message: "Yes to the parts. No tracker, I do git myself, and I want to approve every plan and merge myself." With the private repository: "Yes to the parts. tickets=github git=pr plans=ask, Approver: report."
- The plan for part 1 is ready: stop here, or say "Approved" and let it build.

Then start a new session and say `/android-sdlc:orchestrator status`.

## Check

- [ ] It creates nothing before you say yes to the parts.
- [ ] It asks about the settings once, and saves your answer in `CLAUDE.local.md`.
- [ ] With GitHub: one parent issue, and one for each part with its criteria and what it waits for. `parts.md` has the links.
- [ ] It goes on to the plan of part 1 without asking whether it should.
- [ ] The new session tells you where things stand and what it needs from you, and changes nothing.

## Worth pointing out

It stops for the parts and for the plan, and not in between.
