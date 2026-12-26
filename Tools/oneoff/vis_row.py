p = "Android/app/src/main/kotlin/app/vikey/ui/MainScreen.kt"
s = open(p, encoding="utf-8").read()
if "R.string.visualizer" in s:
    print("[OK] row already present")
else:
    block = '''                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer, R.string.visualizer_tip, Modifier.weight(1f))
                    var vis by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER, 0)) }
                    var visOpen by remember { mutableStateOf(false) }
                    val visNames = listOf(stringResource(R.string.vis_off), stringResource(R.string.vis_bars), stringResource(R.string.vis_wave), stringResource(R.string.vis_particles), stringResource(R.string.vis_pulse))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { visOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(visNames[vis.coerceIn(0, 4)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(visOpen, { visOpen = false }) {
                            visNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { vis = i; prefs.edit().putInt(Settings.VISUALIZER, i).apply(); visOpen = false }, leadingIcon = { if (vis == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
'''
    anchor = "                ToggleRow(R.string.number_row"
    i = s.find(anchor)
    if i == -1:
        print("[ERR] anchor ToggleRow(number_row) not found — send the settings block to me")
    else:
        s = s[:i] + block + s[i:]
        open(p, "w", encoding="utf-8").write(s)
        print("[UP] MainScreen.kt: visualizer row inserted")
