#!/bin/bash
# Prepares a fresh copy of the sample app at the starting point of one scenario.
#
#   scenarios/setup.sh 05            makes ~/android-sdlc-demo/05
#   scenarios/setup.sh 05 --fresh    throws the old copy away and starts again
#
# Set DEMO_DIR to use another folder.
set -euo pipefail

here="$(cd "$(dirname "$0")" && pwd)"
demo_root="${DEMO_DIR:-$HOME/android-sdlc-demo}"
marker=".android-sdlc-demo"

usage() { sed -n '2,7p' "$0" | sed 's/^# \{0,1\}//'; exit 1; }

number="${1:-}"
[[ "$number" =~ ^[0-9]{2}$ ]] || usage
[[ $# -le 1 || "${2:-}" == "--fresh" ]] || usage

# What each scenario builds on, oldest first. Every name is a folder in states/.
designed="01 03 05 06"
built="$designed 11 12"
case "$number" in
  01)             chain="" ;;
  02|03|04|19|22|26|28|31|33)
                  chain="01" ;;
  05)             chain="01 03" ;;
  06|08)          chain="01 03 05" ;;
  10)             chain="01 10-setup" ;;
  21)             chain="$built 21-setup" ;;
  07)             chain="01 03 05 07-setup" ;;
  09|30)          chain="01 09-setup" ;;
  11)             chain="$designed" ;;
  12)             chain="$designed 11" ;;
  13|16|29)       chain="$built" ;;
  14)             chain="$built 14-setup" ;;
  15|23)          chain="$built 14-setup 14" ;;
  24|32)          chain="$built 24-setup" ;;
  25)             chain="$built 25-setup" ;;
  27)             chain="$built 27-setup" ;;
  17)             chain="$built 16" ;;
  18)             chain="01 09-setup 09" ;;
  20)             chain="01 20-setup" ;;
  *) echo "There is no scenario $number."; exit 1 ;;
esac

target="$demo_root/$number"
if [[ -e "$target" ]]; then
  if [[ "${2:-}" != "--fresh" ]]; then
    echo "$target already exists. Add --fresh to throw it away and start again."
    exit 1
  fi
  # Only delete a folder that this script made.
  if [[ ! -f "$target/.git/$marker" ]]; then
    echo "$target was not made by this script, so it stays. Move it away first."
    exit 1
  fi
  rm -rf "$target"
fi

commit() {
  git -C "$target" add -A
  git -C "$target" -c user.name=demo -c user.email=demo@example.com -c commit.gpgsign=false commit -qm "$1"
}

mkdir -p "$target"
git -C "$target" init -q
touch "$target/.git/$marker"
cp -R "$here/sample-app/." "$target/"
commit "Sample app"
for state in $chain; do
  cp -R "$here/states/$state/." "$target/"
  commit "State $state"
done

# Gradle needs to know where the Android SDK is. This file is ignored by git.
for sdk in "${ANDROID_HOME:-}" "$HOME/Library/Android/sdk" "$HOME/Android/Sdk"; do
  if [[ -n "$sdk" && -d "$sdk" ]]; then
    echo "sdk.dir=$sdk" > "$target/local.properties"
    break
  fi
done
[[ -f "$target/local.properties" ]] || echo "Android SDK not found. Set ANDROID_HOME and run this again."

echo "Ready: $target"
echo
echo "  cd \"$target\""
echo "  claude --plugin-dir \"$(dirname "$here")\""
echo
echo "Then follow $(ls "$here/$number"-*.md 2>/dev/null || echo "the scenario file")"
