// Typing test for the Engine: Telex, VNI and Telex + VNI (vTelexStyle 0, 3, 4). Types the keys of each case in cases.tsv
// through VikeyDriver (as the phone keyboard does) and compares the text left in the field. '<' is Backspace.
// Build and run: bash run.sh   (needs a C++17 compiler; the engine's data tables make the first build slow)
#include "Driver.h"
#include <cstdio>
#include <cstdlib>
#include <codecvt>
#include <fstream>
#include <iostream>
#include <locale>
#include <sstream>
#include <string>
int vLanguage = 1, vSwitchKeyStatus = 0, vCheckSpelling = 1, vUseModernOrthography = 1, vRestoreIfWrongSpelling = 1,
    vFixRecommendBrowser = 1, vUseSmartSwitchKey = 0, vOtherLanguage = 0, vAutoSwitchByTyping = 1;
static bool keyFor(char16_t c, Uint16& key, bool& shift) {
    static const Uint16 letters[26] = {KEY_A,KEY_B,KEY_C,KEY_D,KEY_E,KEY_F,KEY_G,KEY_H,KEY_I,KEY_J,KEY_K,KEY_L,KEY_M,KEY_N,KEY_O,KEY_P,KEY_Q,KEY_R,KEY_S,KEY_T,KEY_U,KEY_V,KEY_W,KEY_X,KEY_Y,KEY_Z};
    static const Uint16 digits[10] = {KEY_0,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9};
    shift = false;
    if (c >= 'a' && c <= 'z') { key = letters[c - 'a']; return true; }
    if (c >= 'A' && c <= 'Z') { key = letters[c - 'A']; shift = true; return true; }
    if (c >= '0' && c <= '9') { key = digits[c - '0']; return true; }
    switch (c) {
        case ' ': key = KEY_SPACE; return true; case '.': key = KEY_DOT; return true; case ',': key = KEY_COMMA; return true; case '-': key = KEY_MINUS; return true;
    }
    return false;
}
static std::string typeKeys(int style, int autosw, const std::string& keys, std::wstring_convert<std::codecvt_utf8_utf16<char16_t>, char16_t>& cv) {
    vSmartMarks = style >= 10 ? 1 : 0; style %= 10;   // 10, 13, 14: Telex, VNI, Telex + VNI with Auto-close marks
    vTelexStyle = style; vCheckSpelling = 1; vSetCheckSpelling(); vRestoreIfWrongSpelling = 1; vUseModernOrthography = 1; vLanguage = 1;
    VikeyDriver d; d.pauseAfterManual = 0; d.autoSwitch = autosw != 0; vTelexStyle = style;
    std::u16string field, in = cv.from_bytes(keys);
    double now = 0;
    d.resetContext(); d.press(KEY_SPACE, false, now += 0.2); d.press(KEY_SPACE, false, now += 0.2); d.resetContext();   // every case starts a fresh word
    for (char16_t c : in) {
        Uint16 key; bool shift;
        if (c == u'<') {
            VKEdit e = d.press(KEY_DELETE, false, now += 0.2);
            if (e.deleteCount == 0 && e.text.empty()) { if (!field.empty()) field.pop_back(); continue; }
            if ((size_t)e.deleteCount <= field.size()) field.erase(field.size() - e.deleteCount); else field.clear();
            field += e.text; continue;
        }
        if (!keyFor(c, key, shift)) { d.resetContext(); field.push_back(c); continue; }
        VKEdit e = d.press(key, shift, now += 0.2);
        if ((size_t)e.deleteCount <= field.size()) field.erase(field.size() - e.deleteCount); else field.clear();
        field += e.text;
    }
    return cv.to_bytes(field);
}
int main(int argc, char** argv) {
    std::ifstream f(argc > 1 ? argv[1] : "cases.tsv");
    std::wstring_convert<std::codecvt_utf8_utf16<char16_t>, char16_t> cv;
    std::string line; int total = 0, bad = 0;
    while (std::getline(f, line)) {
        if (line.empty() || line[0] == '#') continue;
        std::vector<std::string> p; std::stringstream ss(line); std::string t;
        while (std::getline(ss, t, '\t')) p.push_back(t);
        if (p.size() < 4) continue;
        std::string got = typeKeys(atoi(p[0].c_str()), atoi(p[1].c_str()), p[2], cv);
        total++;
        if (got != p[3]) { bad++; std::printf("FAIL style %s auto %s: %s -> %s (expected %s)\n", p[0].c_str(), p[1].c_str(), p[2].c_str(), got.c_str(), p[3].c_str()); }
    }
    std::printf("%d cases, %d failed\n", total, bad);
    return bad;
}
