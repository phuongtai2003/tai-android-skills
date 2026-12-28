# Recording evidence

Name each file after the criterion it proves.

```bash
E=docs/features/<feature>/evidence && mkdir -p "$E"

# Screenshot
adb exec-out screencap -p > "$E/AC-1-success.png"

# Video: start it in the background, do the flow, then copy the file
adb shell screenrecord --time-limit 60 /sdcard/AC-1.mp4
adb pull /sdcard/AC-1.mp4 "$E/"

# Errors from the app
adb logcat -d '*:E' > "$E/errors.log"
```

Use test accounts and made-up data. Evidence often ends up in a PR, so it must not show real people's details.
