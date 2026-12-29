# Android CLI

Google's `android` command. Use it when `android --version` works. If it is missing, use `adb` and go on: suggest it to the developer, but don't install it. Builds and tests stay with Gradle.

## See a screen without a device

```bash
android preview list :app
android preview render :app --fqn=com.example.HomePreviewsKt.EmptyPreview --output="$E"
```

- **It needs a `@Preview`** that calls the real screen with a fixed state, and `androidx.compose.ui:ui-tooling` as a `debugImplementation`. That is a new library if the project doesn't have it, so it needs approval.
- **Check the exit code, then open the image.** A render that fails writes a PNG too.
- **`@Preview(fontScale = 2f)`** shows large text.
- **It shows how one state looks.** Taps, scrolling, navigation, animation and real data need a device.

## Use the app on a device

Name the device in every command (`--device`, or `-s` for `adb`). Without it, a phone that the developer has connected could be used, and `layout` and `input` install a helper app.

```bash
android emulator list
android emulator start --headless <name>      # returns when it is ready
D=emulator-5554                               # from its output
android run :app --device=$D                  # build, install, open
android layout --device=$D --flat             # what is on the screen, as JSON
android input --device=$D tap 'text=Export'   # also desc=, id=, and text '<words>' '<field>', scroll, swipe, key back
android screen capture --device=$D -o "$E/AC-1-success.png"
android emulator stop $D                      # only one that you started
```

- **`success` only means that it tapped,** even on a disabled button. Read the layout again to see what changed.
- **Exit code 1** means no match, or more than one. `text=` finds parts of a text, so use `'text=/^Export$/'` for the exact one.
- **Test tags are not in the layout,** unless the app sets `testTagsAsResourceId`. Use the text or the description.
- **"Could not obtain idle state":** try once more, then add `--no-idle` to `layout` or `--idle-interval=0` to `input`.
