p = "Android/app/src/main/kotlin/app/vikey/ime/VikeyIME.kt"
s = open(p, encoding="utf-8").read()
if "visualizer?.kick()" in s:
    print("[OK] kick already present"); raise SystemExit
a = "override fun keyboardDidTap(kind: KeyKind) {"
i = s.find(a)
if i == -1:
    print("[ERR] keyboardDidTap not found"); raise SystemExit
i += len(a)
s = s[:i] + "\n        visualizer?.kick()" + s[i:]
open(p, "w", encoding="utf-8").write(s)
print("[UP] VikeyIME.kt: kick() on every key tap")
