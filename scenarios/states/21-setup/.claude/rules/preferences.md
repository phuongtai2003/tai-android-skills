# Developer preferences

These win over `conventions.md` if they disagree.

- Never use `LiveData` or `MutableLiveData` in new code. Use `StateFlow` (or Compose state). Do not add new LiveData dependencies. Leave existing LiveData alone unless the task is to migrate it. (assumed: applies to the whole team)
- Write test names as full sentences in backticks, for example `` `shows empty when there are no expenses` ``. (assumed: applies to the whole team)
- Features, bugs and refactorings: load the skill `android-sdlc:flow` before you start. When I ask for only one phase, load the `android-sdlc` skill of that phase. "Can we build this?" is `requirements`, "what could this break?" is `review`, and "is it safe?" is `security-testing`. Questions about how code works and one-line changes need no skill.
