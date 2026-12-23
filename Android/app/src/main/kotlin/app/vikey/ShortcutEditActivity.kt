package app.vikey

import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.InputFilter
import android.text.InputType
import android.view.Gravity
import android.view.WindowManager
import android.widget.*
import app.vikey.ime.NotesStore
import app.vikey.ime.Settings
import app.vikey.ime.ShortcutStore
import app.vikey.ime.UiLocale

/** Hộp "Gõ tắt": chữ viết tắt (a–z) và nội dung đầy đủ; Dán, Xoá (khi sửa), Hủy/Xong, Lưu. */
class ShortcutEditActivity : Activity() {
    /** Android 12 and older: the language chosen inside TKey. */
    override fun attachBaseContext(base: Context) { super.attachBaseContext(UiLocale.wrap(base)) }

    private var exitHook: (() -> Unit)? = null
    @Deprecated("back") override fun onBackPressed() { exitHook?.invoke() ?: super.onBackPressed() }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val d = resources.displayMetrics.density
        val idx = intent.getIntExtra("index", -1)
        val old = if (idx >= 0) ShortcutStore.all(this).getOrNull(idx) else null
        fun s(id: Int, vararg a: Any): String = getString(id, *a)
        fun toast(m: String) = Toast.makeText(applicationContext, m, Toast.LENGTH_SHORT).show()

        val head = TextView(this).apply { textSize = 20f; text = s(R.string.sc_shortcut) }
        val abbr = EditText(this).apply {
            hint = s(R.string.sc_shortcut_letters_az_e_g_addr)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            filters = arrayOf(InputFilter { src, _, _, _, _, _ -> src.filter { it in 'a'..'z' || it in 'A'..'Z' }.toString().lowercase() }, InputFilter.LengthFilter(20))
            setText(old?.first ?: "")
        }
        val full = EditText(this).apply {
            hint = s(R.string.sc_full_text_vars); gravity = Gravity.TOP; minLines = 4
            filters = arrayOf(InputFilter.LengthFilter(NotesStore.MAX)); setText(old?.second ?: "")
        }
        var saved = 0
        fun confirmExit(msg: String) {
            android.app.AlertDialog.Builder(this).setMessage(msg)
                .setPositiveButton(s(R.string.sc_exit)) { _, _ -> finish() }
                .setNegativeButton(s(R.string.sc_stay), null).show()
        }
        fun changed() = (abbr.text.isNotBlank() || full.text.isNotBlank()) &&
            (abbr.text.toString() != (old?.first ?: "") || full.text.toString().trim() != (old?.second ?: ""))
        fun tryExit() {
            when {
                changed() -> confirmExit(s(R.string.sc_this_shortcut_isn_t_saved_exit_wit))
                idx < 0 && saved == 0 -> confirmExit(s(R.string.sc_you_haven_t_entered_a_shortcut_exi))
                else -> finish()
            }
        }
        exitHook = { tryExit() }

        val paste = Button(this).apply {
            text = s(R.string.sc_paste); setOnClickListener {
                val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val t = cm.primaryClip?.getItemAt(0)?.coerceToText(this@ShortcutEditActivity)?.toString().orEmpty()
                full.text.insert(full.selectionStart.coerceAtLeast(0), t)
            }
        }
        val cancel = Button(this).apply { text = if (idx >= 0) s(R.string.sc_cancel) else s(R.string.sc_done); setOnClickListener { tryExit() } }
        val save = Button(this).apply {
            text = s(R.string.sc_save); setOnClickListener {
                val k = abbr.text.toString().trim(); val v = full.text.toString().trim()
                if (k.isEmpty() || v.isEmpty()) { toast(s(R.string.sc_enter_both_the_shortcut_and_its_te)); return@setOnClickListener }
                ShortcutStore.put(this@ShortcutEditActivity, idx, k, v)
                toast(s(R.string.sc_saved))
                if (idx >= 0) finish()
                else { saved++; if (Settings.bool(this@ShortcutEditActivity, Settings.NOTES_STAY)) { abbr.setText(""); full.setText(""); abbr.requestFocus() } else finish() }
            }
        }
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        fun add(bt: Button) {
            bt.textSize = 13f; bt.minWidth = 0; bt.minimumWidth = 0
            bt.setPadding((6 * d).toInt(), 0, (6 * d).toInt(), 0)
            row.addView(bt, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        add(paste)
        if (idx >= 0) add(Button(this).apply {
            text = s(R.string.sc_delete); setOnClickListener { ShortcutStore.remove(this@ShortcutEditActivity, idx); toast(s(R.string.n_deleted)); finish() }
        })
        add(cancel); add(save)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding((20 * d).toInt(), (20 * d).toInt(), (20 * d).toInt(), (8 * d).toInt())
            addView(head); addView(abbr); addView(full); addView(row)
        }
        setContentView(box)
        window.setLayout((resources.displayMetrics.widthPixels * 0.92f).toInt(), WindowManager.LayoutParams.WRAP_CONTENT)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
        abbr.requestFocus()
    }
}
