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

/** Hộp \"Gõ tắt\": chữ viết tắt (a–z) và nội dung đầy đủ; Dán, Xoá (khi sửa), Hủy/Xong, Lưu. */
class ShortcutEditActivity : Activity() {
    private var exitHook: (() -> Unit)? = null
    @Deprecated("back") override fun onBackPressed() { exitHook?.invoke() ?: super.onBackPressed() }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val d = resources.displayMetrics.density
        val idx = intent.getIntExtra("index", -1)
        val old = if (idx >= 0) ShortcutStore.all(this).getOrNull(idx) else null
        val vi = resources.configuration.locales[0].language == "vi"
        fun s(v: String, e: String) = if (vi) v else e
        fun toast(m: String) = Toast.makeText(applicationContext, m, Toast.LENGTH_SHORT).show()

        val head = TextView(this).apply { textSize = 20f; text = s("Gõ tắt", "Shortcut") }
        val abbr = EditText(this).apply {
            hint = s("Viết tắt (chữ thường a–z, ví dụ: stk)", "Shortcut (letters a–z, e.g. addr)")
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            filters = arrayOf(InputFilter { src, _, _, _, _, _ -> src.filter { it in 'a'..'z' || it in 'A'..'Z' }.toString().lowercase() }, InputFilter.LengthFilter(20))
            setText(old?.first ?: "")
        }
        val full = EditText(this).apply {
            hint = s("Nội dung đầy đủ…", "Full text…"); gravity = Gravity.TOP; minLines = 4
            filters = arrayOf(InputFilter.LengthFilter(NotesStore.MAX)); setText(old?.second ?: "")
        }
        var saved = 0
        fun confirmExit(msg: String) {
            android.app.AlertDialog.Builder(this).setMessage(msg)
                .setPositiveButton(s("THOÁT", "EXIT")) { _, _ -> finish() }
                .setNegativeButton(s("Ở LẠI", "STAY"), null).show()
        }
        fun changed() = (abbr.text.isNotBlank() || full.text.isNotBlank()) &&
            (abbr.text.toString() != (old?.first ?: "") || full.text.toString().trim() != (old?.second ?: ""))
        fun tryExit() {
            when {
                changed() -> confirmExit(s("Gõ tắt chưa được lưu. Bạn có chắc muốn thoát và không lưu?", "This shortcut isn't saved. Exit without saving?"))
                idx < 0 && saved == 0 -> confirmExit(s("Bạn chưa nhập gõ tắt nào. Thoát và không lưu?", "You haven't entered a shortcut. Exit without saving?"))
                else -> finish()
            }
        }
        exitHook = { tryExit() }

        val paste = Button(this).apply {
            text = s("Dán", "Paste"); setOnClickListener {
                val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val t = cm.primaryClip?.getItemAt(0)?.coerceToText(this@ShortcutEditActivity)?.toString().orEmpty()
                full.text.insert(full.selectionStart.coerceAtLeast(0), t)
            }
        }
        val cancel = Button(this).apply { text = if (idx >= 0) s("HỦY", "CANCEL") else s("XONG", "DONE"); setOnClickListener { tryExit() } }
        val save = Button(this).apply {
            text = s("LƯU", "SAVE"); setOnClickListener {
                val k = abbr.text.toString().trim(); val v = full.text.toString().trim()
                if (k.isEmpty() || v.isEmpty()) { toast(s("Cần nhập cả chữ viết tắt và nội dung", "Enter both the shortcut and its text")); return@setOnClickListener }
                ShortcutStore.put(this@ShortcutEditActivity, idx, k, v)
                toast(s("Đã lưu", "Saved"))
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
            text = s("XOÁ", "DELETE"); setOnClickListener { ShortcutStore.remove(this@ShortcutEditActivity, idx); toast(s("Đã xoá", "Deleted")); finish() }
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
