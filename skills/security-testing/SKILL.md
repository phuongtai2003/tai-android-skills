---
name: security-testing
description: Check an Android feature, or a whole app, for the common security and privacy mistakes (leaked secrets, private data in logs, unsafe storage or network settings, screens and files open to other apps, unchecked input, vulnerable libraries) and write a security report with evidence. Use after a feature is tested, before a PR or a release, or when the developer asks whether the app is safe, secure or leaking data.
argument-hint: "[model=<model>] [feature name, and part number if it was split, or the whole app]"
---

# Security testing

## Purpose

Find the common mistakes that put users at risk, before someone else does.

## End goals

- `docs/features/<feature>/security-report.md` (or `security-report-part-<n>.md`), with a result for every check that applies. For the whole app: `docs/security-report.md`.
- `evidence/security/` next to the report, with the lint result, the merged manifest, the library answers, and what a device showed.
- Every problem has a place in the code, a way someone could misuse it, and a fix.

## How to do it

1. **Set the scope.** Start from `git diff --stat` against the branch the feature will be merged into, and read the diff file by file instead of all at once. For a feature: its code, resources, manifest and Gradle changes, new files included, plus the existing code it passes data to. Check the whole app only when asked. Look for anything the requirements and the plan don't mention, like a new receiver or permission. Nobody agreed to it, so ask about it. From the documents you need the criteria and steps of the plan, `Constraints` in `requirements.md`, and what the security reports of earlier parts leave for this one. Read those sections, not the whole files.
2. **Know what needs protecting.** Write down which private data the feature handles (personal details, money, health, passwords, tokens), and where that data comes in, is kept, and goes out. This decides how serious a problem is.
3. **Let the tools look first.** Run release lint and read its `Security` findings. Read the merged manifest, because libraries add their own permissions and components. Look up the libraries this feature added or updated, or all of them for the whole app.
4. **Go through the checks below.** Read the code behind every hit. A match in a search is a lead, not a problem.
5. **Try it on a device,** if one is connected. Ask before you install anything on a device that you did not start yourself. Use the feature with made-up data, then look at what it left in the log and in the app's files. Open its deep links and exported screens with wrong and missing values.
6. **Give each check one result** and write the report: PASS, FAIL, INCONCLUSIVE, NOT RUN, or "doesn't apply" with the reason. When you check again after a fix, update the same report and list what is fixed.

## Checks for every app

| Check | It is a problem when |
|---|---|
| **Secrets** | A password, private key or server key is in the code, resources, Gradle files or `BuildConfig`. Anyone can read what is inside an APK. Some keys are meant to be public, like a Maps key: check that they are restricted |
| **Logs, crash reports, analytics** | They contain private data, tokens or whole requests, for example an HTTP logger that also runs in release |
| **Stored data** | Passwords, tokens or very private data are kept as plain text, files with private data are in shared storage or stay around longer than needed, or backups include data that should stay on the phone |
| **Network** | Traffic can go over `http://` or `ws://`, release builds trust certificates that users install, or code accepts every certificate or host name |
| **Open doors** | Another app can open a screen, service, receiver or provider that was not meant for it, a `FileProvider` shares more folders than needed, a `PendingIntent` is mutable without a reason, or private data goes out in an intent that any app can receive |
| **Input from outside** | Values from deep links, intents, files or the server are used without a check: in SQL text, file paths, a WebView, or to start an action the user did not ask for |
| **Permissions** | The app asks for more than the feature needs, or a system picker could do it without a permission |
| **Libraries** | A library that was added or updated has a known vulnerability, or comes from a repository you can't trust |
| **Release build** | It is debuggable, or it still has test servers, test accounts or debug screens |

## Only when the feature uses it

| Feature has | Also check |
|---|---|
| A WebView | JavaScript, file access and `addJavascriptInterface` are off for pages you don't control, and certificate errors stop the page |
| Login | Tokens are protected with a key from the Android Keystore, logging out removes them here and on the server, and the server decides what a user may do |
| Fingerprint or face unlock | It unlocks a key (`CryptoObject`). A plain yes or no in the code is easy to skip |
| Its own encryption | It uses AES-GCM with keys from the Android Keystore and `SecureRandom`. No ECB, DES, MD5, SHA-1, or keys and IVs in the code |
| Passwords, cards or health data on screen | The screen blocks screenshots (`FLAG_SECURE`), the keyboard doesn't learn the text, and copied text is marked as sensitive |
| Analytics or ads | Nothing is collected before the user agrees, and the Play Data safety form says the same as the code |

## Commands

```bash
# Build the release and run lint on it, then show only the security findings
./gradlew assembleRelease lintRelease
grep -B4 'category="Security' <module>/build/reports/lint-results-release.xml

# The manifest with everything the libraries added
find . -path '*merged_manifest/release*' -name AndroidManifest.xml

# All libraries that go into the release
./gradlew <module>:dependencies --configuration releaseRuntimeClasspath

# Known vulnerabilities of one public library. {} means none are known. For many at once: /v1/querybatch
curl -s https://api.osv.dev/v1/query -d '{"package":{"ecosystem":"Maven","name":"<group>:<artifact>"},"version":"<version>"}'

# On a device, with a debug build: what the app wrote to the log and to its own files
adb logcat -d --pid="$(adb shell pidof -s <app id>)"
adb shell run-as <app id> ls -R .
```

If the project has its own scanner, for libraries or for secrets, use that too. Never send the names of internal libraries to a public service.

## Running on another model

The developer can add `model=<name>` (`haiku`, `sonnet`, `opus` or `fable`) or say it in words. Without it, do the work here, with the model of this session.

With a model, start the agent `android-sdlc:security-tester` on it. (If you are that agent, skip this section.) Give it the project folder, the path of the plan, the branch to compare with and the developer's own words. Give paths instead of retelling the files. It ends with its questions when it has any. Ask them yourself, and send the answers to the same agent. If the model is not available, say so and ask. Don't quietly use another one.

When it is done, open the code behind every problem and every PASS that matters, and check that the report is right. Send mistakes back to the same agent, and report only what you checked.

## Rules

- **No misuse, no problem.** If you can't say who could misuse it and how, don't report it as a problem. A long list of maybes hides the real ones.
- **Don't trust old advice.** Check what the project's min and target SDK already do. For example, plain HTTP is off by default from target SDK 28, and `EncryptedSharedPreferences` is deprecated.
- **Hide what you find.** Never copy a secret or real user data into the report or the evidence. Show the place and the first few characters. A secret that was ever committed must be replaced, because deleting the line doesn't remove it from git.
- **Test only this app,** on a test device with test accounts. Don't attack servers or other apps.
- **Don't change the app here.** The fix belongs to `implementation`, and then you check again.
- **Say what this is not.** This finds common mistakes. It is not a penetration test. For an app with payments, health data or a high risk of attack, recommend one. Leave root detection, protection against tampering and certificate pinning to that discussion.

## Output

```
# <Feature> security report
Date, commit, device or "no device"

## Verdict             Ready, or Not ready and why
## What needs protecting    the private data, and where it comes in, is kept and goes out
## Problems            "None found", or for each: must fix or should fix, new or already there, file:line, how it can be misused, the fix.
                       Then what looked risky but isn't, and why
## Checks              table: check | result | how it was checked
## Not covered         what nobody has checked yet, and who should
```

- **Must fix:** someone could realistically get at private data, money or an account, or act as the user.
- **Should fix:** it makes an attack easier, but does no harm by itself.

"Ready" means no open must-fix problem that this feature added or made worse. List older problems too, but let the developer decide when to fix them.

## When finished

Show the verdict and the must-fix problems first, each in one or two plain sentences. If something must be fixed, go back to `implementation`, then run `testing` and this phase again for what changed. If the feature was split and the part is ready, go on to `planning` for the next part.
