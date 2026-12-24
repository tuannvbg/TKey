#!/data/data/com.termux/files/usr/bin/bash
# commit + push + watch the Android build
msg="${1:-update}"
git add -A && git commit -m "$msg" && git push || exit 1
ID=$(gh run list -R tuannvbg/TKey -L 10 --json databaseId,status --jq '[.[]|select(.status!="completed")][0].databaseId')
echo "Run: $ID"
gh run watch "$ID" -R tuannvbg/TKey --exit-status
