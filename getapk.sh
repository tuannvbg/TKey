#!/data/data/com.termux/files/usr/bin/bash
# Download the latest successful Android APK of the current branch,
# rename it by version, and copy it to Download.
set -uo pipefail
REPO="tuannvbg/TKey"
DEST="/storage/emulated/0/Download"
cd "$(dirname "$0")" 2>/dev/null || { echo "Cannot cd to script dir"; exit 1; }
git config --global --add safe.directory "$(pwd)" 2>/dev/null

BR="$(git rev-parse --abbrev-ref HEAD)"
VER="$(sed -n 's/.*MARKETING_VERSION:[[:space:]]*"\([^"]*\)".*/\1/p' project.yml 2>/dev/null | head -1)"
[ -z "${VER:-}" ] && VER="unknown"

ID=$(gh run list -R "$REPO" --workflow android.yml --branch "$BR" -L 1 \
      --json databaseId,conclusion --jq '.[0] | select(.conclusion=="success") | .databaseId')
if [ -z "${ID:-}" ]; then
  echo "No successful Android run on branch $BR."
  gh run list -R "$REPO" --workflow android.yml --branch "$BR" -L 3
  exit 1
fi

TMP="$(mktemp -d)"
echo "Branch: $BR  Version: $VER  Run: $ID"
gh run download "$ID" -R "$REPO" -D "$TMP" || { rm -rf "$TMP"; exit 1; }

APK="$(find "$TMP" -name '*.apk' | head -1)"
if [ -z "${APK:-}" ]; then echo "No APK inside the artifact."; rm -rf "$TMP"; exit 1; fi

OUT="$DEST/TKey-${VER}-${BR}.apk"
mkdir -p "$DEST"
cp "$APK" "$OUT" || { echo "Copy failed. Run: termux-setup-storage"; rm -rf "$TMP"; exit 1; }
rm -rf "$TMP"

echo "Saved: $OUT"
ls -lh "$OUT"
