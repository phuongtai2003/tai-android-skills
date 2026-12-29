# Recording evidence

Save one picture or video for each criterion that no test shows, and name it after the criterion. Save no logs of runs that passed, because the numbers are in the report.

```bash
E=docs/features/<feature>/evidence && mkdir -p "$E"
D=<the device from adb devices>

# How a state looks, without a device: see android-cli.md
android preview render <target> --fqn=<preview> --output="$E" --component-tree

# Screenshot. Without the Android CLI: adb -s $D exec-out screencap -p > "$E/AC-1-success.png"
android screen capture --device=$D -o "$E/AC-1-success.png"

# Video: start it in the background, do the flow, then copy the file
adb -s $D shell screenrecord --time-limit 60 /sdcard/AC-1.mp4
adb -s $D pull /sdcard/AC-1.mp4 "$E/"

# Errors from the app
adb -s $D logcat -d '*:E' > "$E/errors.log"
```

Use test accounts and made-up data. Evidence often ends up in a PR, so it must not show real people's details. It doesn't belong in git: if the folder isn't ignored yet, offer to add `docs/features/*/evidence/` to `.gitignore`.
