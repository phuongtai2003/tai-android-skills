# Stop a mistake that keeps coming back

A written rule can be overlooked. If the same mistake happened twice, look for something that stops it.

1. **Name the mistake** and show where it happened.
2. **Take the first of these that works:**
   1. The code makes it impossible: a type that can't hold the wrong value, or the old way deleted.
   2. A lint, detekt or ktlint rule reports it and says what to use instead.
   3. A test fails.
   4. A written rule, only for what needs judgment.
3. **Ask** before you add a tool or change the build.
4. **Prove it.** Show that the check catches the mistake as it really happened.
5. **Remove or shorten the written rule,** and say what checks it now.

**Reply:** the mistake, what stops it now, the proof, and why nothing higher in the list works.
