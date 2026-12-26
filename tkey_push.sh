#!/usr/bin/env bash
# usage: bash tkey_push.sh "commit message"
# check refs -> stage a fixed list of paths -> show diff -> ask -> commit + push -> watch the Android build
cd ~/Vikey || exit 1
git config --global --add safe.directory "$(pwd)" 2>/dev/null
msg="${1:-TKey update}"

if [ -f check_refs.py ]; then
  python3 check_refs.py || { echo "Stop: fix the missing references first (nothing was pushed)."; exit 1; }
else
  echo "(check_refs.py not found - skipped)"
fi

find Android -name "*.bak" -delete
git add Android
for f in project.yml ROADMAP.md IDEAS.md README*.md; do
  [ -f "$f" ] && git add -- "$f"
done

if git diff --cached --quiet; then
  echo "Nothing staged - watching the latest Android run instead."
else
  git diff --cached --stat | tail -15
  echo "$(git ls-files --others --exclude-standard | wc -l) untracked file(s) left out."
  read -r -p "Commit and push? [y/N] " a
  [ "$a" = "y" ] || { echo "Cancelled (changes stay staged)."; exit 1; }
  git commit -m "$msg" && git push || exit 1
  sleep 5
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
