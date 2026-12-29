# Commands

```bash
# Build the release and run lint on it, then show only the security findings
./gradlew assembleRelease lintRelease
grep -B4 'category="Security' <module>/build/reports/lint-results-release.xml

# The manifest with everything the libraries added
find . -path '*merged_manifest/release*' -name AndroidManifest.xml

# With the Android CLI: basic info, permissions, and R8 optimization in the finished .apk, .aab or .aar (categories: basic, permissions, optimization; add -f json for structured output)
android analyze --analysis=basic,permissions,optimization <the release .apk or .aab>

# All libraries that go into the release
./gradlew <module>:dependencies --configuration releaseRuntimeClasspath

# Known vulnerabilities of one public library. {} means none are known. For many at once: /v1/querybatch
curl -s https://api.osv.dev/v1/query -d '{"package":{"ecosystem":"Maven","name":"<group>:<artifact>"},"version":"<version>"}'

# On a device, with a debug build: what the app wrote to the log and to its own files
adb -s <device> logcat -d --pid="$(adb -s <device> shell pidof -s <app id>)"
adb -s <device> shell run-as <app id> ls -R .
```

If the project has its own scanner, for libraries or for secrets, use that too. Never send the names of internal libraries to a public service.
