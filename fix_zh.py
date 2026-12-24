import os
d = "Android/app/src/main/res/values-zh"
os.makedirs(d, exist_ok=True)
t = dict(christmas="圣诞节", newyear="新年", tet="农历新年", midautumn="中秋节", nationalday="国庆节", valentine="情人节", spring="春天", auto="自动", snow="雪", confetti="彩纸", fireworks="烟花", blossom="樱花", today="今天是%1$s", offt="今天关闭")
xml = ['<resources>']
xml += [
 f'    <string name="holiday_christmas">{t["christmas"]}</string>',
 f'    <string name="holiday_newyear">{t["newyear"]}</string>',
 f'    <string name="holiday_tet">{t["tet"]}</string>',
 f'    <string name="holiday_midautumn">{t["midautumn"]}</string>',
 f'    <string name="holiday_nationalday">{t["nationalday"]}</string>',
 f'    <string name="holiday_valentine">{t["valentine"]}</string>',
 f'    <string name="holiday_spring">{t["spring"]}</string>',
 f'    <string name="season_auto">{t["auto"]}</string>',
 f'    <string name="vis_snow">{t["snow"]}</string>',
 f'    <string name="vis_confetti">{t["confetti"]}</string>',
 f'    <string name="vis_fireworks">{t["fireworks"]}</string>',
 f'    <string name="vis_blossom">{t["blossom"]}</string>',
 f'    <string name="season_today">{t["today"]}</string>',
 f'    <string name="season_off_today">{t["offt"]}</string>',
 f'    <string name="visualizer_season">输入效果季节</string>',
 f'    <string name="visualizer_season_tip">选择效果，或自动跟随日历。</string>',
]
xml.append('</resources>')
open(os.path.join(d, "strings_season.xml"), "w", encoding="utf-8").write("\n".join(xml) + "\n")
print("[UP] values-zh/strings_season.xml")
