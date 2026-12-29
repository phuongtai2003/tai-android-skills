# Android CLI

Google's `android` command. Use it when `android --version` works. If it is missing, fall back to `adb` and Gradle and go on: suggest it to the developer, but don't install it. Builds and tests stay with Gradle.

## Environment and project

```bash
android info                                  # SDK path and CLI version (use adb devices / android emulator list for devices)
android describe                              # modules, build targets and artifact paths
android sdk list                              # installed and available SDK packages
```

## Docs and library versions

```bash
android docs search "WorkManager foreground service"
android docs fetch <kb:// address>
```

When Android Studio (Quail 2+) is open, look up current Maven and tool versions instead of guessing (add `--project=<name>` if multiple projects are open):

```bash
android studio version-lookup [--project=<name>] androidx.window:window compose kotlin agp
```

## Topic skills

Official Android skills cover specific APIs and domains (such as on-device AI / ML Kit GenAI, R8, edge-to-edge, Compose, or Wear):

```bash
android skills list
android skills find "genai"                   # search by API or topic keyword
android skills add --agent=claude-code --project=<project folder> <skill-id>   # only after the developer approves
```

- **Suggest matching skills to the developer; don't install them without approval.**
- **Read the description before you suggest one.** The search is loose: `wear` also finds a skill for TV.
- **Always name the agent and the project.** Without them, the skill is installed for every agent on the computer. The name is `claude-code`; `claude` fails.

## See a screen without a device

Use `<target>` for the module and variant, such as `:app` or `:feature:home@demoDebug`.

```bash
android preview list :app
android preview render :app --fqn=com.example.HomePreviewsKt.EmptyPreview --output="$E" --component-tree --daemon
```

- **It needs a `@Preview`** that calls the real screen with a fixed state, and `androidx.compose.ui:ui-tooling` as a `debugImplementation`. That is a new library if the project doesn't have it, so it needs approval.
- **Check the exit code, then open the image.** A render that fails writes a PNG too.
- **`--component-tree`** writes a companion JSON with bounds, `sourceLocation`, `semantics` (`text`, `contentDescription`, `role`, `testTag`, `disabled`), `modifiers` (`padding`, `size`, `clickable`), and any extracted non-default `parameters` (text color and font size are often missing, so look at the image for those). Use it to check structure, states and accessibility (for example, clickable items without `contentDescription` or text). Add `--no-image` for a fast tree-only check.
- **`--daemon`** keeps the renderer warm for 10 minutes of idle time so repeated renders while editing are faster. Stop it early with `android preview release` if needed.
- **`@Preview(fontScale = 2f)`** shows large text.
- **It shows how one state looks.** Taps, scrolling, navigation, animation and real data need a device.

## Use the app on a device

Name the device in every command (`--device`, or `-s` for `adb`). Without it, a phone that the developer has connected could be used, and `layout` and `input` install a helper app.

```bash
android emulator list
android emulator start --headless <name>      # returns when it is ready
D=emulator-5554                               # from its output
android run :app --device=$D                  # build, install, open
android install :app --device=$D              # fast delta install without launching an activity
android layout --device=$D --flat             # interactive elements as JSON (disabled buttons are already included); add --full for non-interactive and hidden ones
android input --device=$D tap 'text=Export'   # also desc=, id=, and text '<words>' '<field>', scroll, swipe, key back
android screen capture --device=$D -o "$E/AC-1-success.png"
android emulator stop $D                      # only one that you started
```

- **`success` only means that it tapped,** even on a disabled button. Read the layout again to see what changed; use `--full` if a non-interactive or hidden overlay may be in the way.
- **Exit code 1** means no match, or more than one. `text=` finds parts of a text, so use `'text=/^Export$/'` for the exact one.
- **Test tags are not in the layout,** unless the app sets `testTagsAsResourceId`. Use the text or the description.
- **"Could not obtain idle state":** try once more, then add `--no-idle` to `layout` or `--idle-interval=0` to `input`.
- **WebViews, custom drawing, or icon-only controls:** when `layout` cannot target an element, annotate a screenshot, open it to read the label `#N`, and resolve its center:
  ```bash
  android screen capture --device=$D --annotate -o /tmp/screen.png
  adb -s $D shell input $(android screen resolve --screenshot /tmp/screen.png --string "tap #7")
  ```
- **No local device or emulator:** if the developer is signed in (`android auth status`) and agrees, you can reserve a remote physical device with `android device remote`.

## Release artifacts

Inspect a built `.apk`, `.aab`, `.jar`, or `.aar` for basic metadata, merged permissions, and R8 shrinking/keep-rule warnings (valid `--analysis` categories: `basic`, `permissions`, `optimization`; omit `--analysis` for all):

```bash
android analyze --analysis=basic,permissions,optimization <artifact>
android analyze --analysis=optimization -f json <artifact>
```

## When Android Studio is open

Only use `android studio` commands if `android studio check` shows this project open **and Gradle-synced** in Android Studio (Quail 2+). If more than one project is open, pass `--project=<name>` (from `android studio check`) to every command. Otherwise fall back to grep and Gradle.

```bash
android studio check
android studio analyze-file [--project=<name>] app/src/main/java/com/example/Screen.kt
android studio find-usages [--project=<name>] --context-file=<file> --short <Symbol>
android studio find-declaration [--project=<name>] --context-file=<file> --short <Symbol>
```

- **Unsynced projects:** `find-usages` can silently miss Kotlin files without returning an error when the project is not Gradle-synced in Android Studio. Cross-check with grep when in doubt.
