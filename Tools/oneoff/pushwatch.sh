#!/data/data/com.termux/files/usr/bin/bash
# commit + push + watch the Android build
# usage: bash pushwatch.sh ["message"]
msg="${1:-update}"
cd "$(dirname "$0")" 2>/dev/null || { echo "Cannot cd to script dir"; exit 1; }
git config --global --add safe.directory "$(pwd)" 2>/dev/null

if ! git diff --quiet || ! git diff --cached --quiet || [ -n "$(git ls-files --others --exclude-standard)" ]; then
  git add -A && git commit -m "$msg" && git push || exit 1
  sleep 5
else
  echo "Nothing to commit - watching the latest Android run instead."
fi

ID=$(gh run list -R tuannvbg/TKey --workflow android.yml -L 5 \
      --json databaseId,status \
      --jq '[.[]|select(.status!="completed")][0].databaseId // empty')

if [ -z "${ID:-}" ]; then
  echo "No Android run in progress. Latest:"
  gh run list -R tuannvbg/TKey --workflow android.yml -L 3
  exit 0
fi

echo "Run: $ID"
if gh run watch "$ID" -R tuannvbg/TKey --exit-status; then
  echo "OK - Android build succeeded"
else
  echo "FAILED - recent errors:"
  gh run view "$ID" -R tuannvbg/TKey --log-failed 2>/dev/null \
    | grep -iE "e: |error|FAILED|Unresolved|Invalid" | head -30
  exit 1
fi
