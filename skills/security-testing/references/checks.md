# Checks

## For every app

| Check | It is a problem when |
|---|---|
| **Secrets** | A password, private key or server key is in the code, resources or Gradle files. Keys that are meant to be public, like a Maps key, must be restricted |
| **Logs, crash reports, analytics** | They contain private data, tokens or whole requests |
| **Stored data** | Private data or tokens are kept as plain text, in shared storage, in backups, or longer than needed |
| **Network** | Traffic can go over plain HTTP, or the app accepts every certificate or host name |
| **Open doors** | Another app can open a screen, service, receiver or provider that was not meant for it, a `FileProvider` shares more folders than needed, a `PendingIntent` is mutable without a reason, or private data goes out in an intent that any app can receive |
| **Input from outside** | Values from deep links, intents, files or the server are used without a check |
| **Permissions** | The app asks for more than the feature needs |
| **Libraries** | A library that was added or updated has a known vulnerability |
| **Release build** | It is debuggable, or still has test servers, test accounts or debug screens |

## Only when the feature uses it

| Feature has | Also check |
|---|---|
| A WebView | JavaScript, file access and `addJavascriptInterface` are off for pages you don't control |
| Login | Tokens are protected with a key from the Android Keystore, and logging out removes them |
| Fingerprint or face unlock | It unlocks a key (`CryptoObject`), not only a yes or no in the code |
| Its own encryption | AES-GCM with keys from the Android Keystore, no old algorithms, no keys in the code |
| Passwords, cards or health data on screen | The screen blocks screenshots (`FLAG_SECURE`) |
| Analytics or ads | Nothing is collected before the user agrees |

Check what the project's min and target SDK already do before you call something a problem (look up API-level defaults with `android docs search` when unsure).
