package app.vikey

import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.WindowManager
import android.widget.*
import app.vikey.ime.NotesStore

/** Hộp "Ghi chú mới": ô nhập (tối đa 1000 ký tự), dán từ clipboard, Hủy / Lưu (và Xoá khi đang sửa). */
class NoteEditActivity : Activity() {
    private var exitHook: (() -> Unit)? = null
    @Deprecated("back") override fun onBackPressed() { exitHook?.invoke() ?: super.onBackPressed() }
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val d = resources.displayMetrics.density
        val idx = intent.getIntExtra("index", -1)
        val old = if (idx >= 0) NotesStore.all(this).getOrNull(idx) else null
        val vi = resources.configuration.locales[0].language == "vi"
        fun s(v: String, e: String) = if (vi) v else e

        val head = TextView(this).apply {
            textSize = 20f
        }
        val field = EditText(this).apply {
            hint = s("Nhập ghi chú…", "Enter note…"); gravity = Gravity.TOP
            minLines = 5; setText(old ?: ""); setSelection(text.length)
            filters = arrayOf(android.text.InputFilter.LengthFilter(NotesStore.MAX))
        }
        var saved = 0   // số ghi chú đã lưu trong phiên này
        fun confirmExit(msg: String) {
            android.app.AlertDialog.Builder(this).setMessage(msg)
                .setPositiveButton(s("THOÁT", "EXIT")) { _, _ -> finish() }
                .setNegativeButton(s("Ở LẠI", "STAY"), null).show()
        }
        fun tryExit() {
            val t = field.text.toString()
            when {
                t.isNotBlank() && t.trim() != (old ?: "") ->
                    confirmExit(s("Ghi chú chưa được lưu. Bạn có chắc muốn thoát và không lưu?", "This note isn't saved. Exit without saving?"))
                idx < 0 && saved == 0 ->
                    confirmExit(s("Bạn chưa nhập ghi chú nào. Thoát và không lưu ghi chú?", "You haven't entered a note. Exit without saving?"))
                else -> finish()
            }
        }
        exitHook = { tryExit() }
        fun refresh() { head.text = s("Ghi chú", "Note") + " (${field.text.length}/${NotesStore.MAX})" }
        refresh()
        field.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(e: Editable?) { refresh() }
            override fun beforeTextChanged(a: CharSequence?, x: Int, y: Int, z: Int) {}
            override fun onTextChanged(a: CharSequence?, x: Int, y: Int, z: Int) {}
        })
        val paste = Button(this).apply {
            text = s("Dán", "Paste"); setOnClickListener {
                val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val t = cm.primaryClip?.getItemAt(0)?.coerceToText(this@NoteEditActivity)?.toString().orEmpty()
                field.text.insert(field.selectionStart.coerceAtLeast(0), t)
            }
        }
        val cancel = Button(this).apply { text = if (idx >= 0) s("HỦY", "CANCEL") else s("XONG", "DONE"); setOnClickListener { tryExit() } }
        val save = Button(this).apply {
            text = s("LƯU", "SAVE"); setOnClickListener {
                val t = field.text.toString()
                if (t.isBlank()) {
                    Toast.makeText(applicationContext, s("Bạn chưa nhập ghi chú, chưa thể lưu", "Nothing to save yet"), Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                if (idx >= 0) {
                    NotesStore.update(this@NoteEditActivity, idx, t)
                    Toast.makeText(applicationContext, s("Đã lưu", "Saved"), Toast.LENGTH_SHORT).show()
                    finish()
                } else if (t.isNotBlank()) {
                    NotesStore.add(this@NoteEditActivity, t); saved++
                    Toast.makeText(applicationContext, s("Đã lưu", "Saved"), Toast.LENGTH_SHORT).show()
                    if (app.vikey.ime.Settings.bool(this@NoteEditActivity, app.vikey.ime.Settings.NOTES_STAY)) field.setText("") else finish()   // theo cài đặt: ở lại nhập tiếp hoặc thoát về menu ghi chú
                }
            }
        }
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        fun add(b: Button) {
            b.textSize = 13f; b.minWidth = 0; b.minimumWidth = 0
            b.setPadding((6 * d).toInt(), 0, (6 * d).toInt(), 0)
            row.addView(b, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        add(paste)
        if (idx >= 0) add(Button(this).apply {
            text = s("XOÁ", "DELETE"); setOnClickListener { NotesStore.remove(this@NoteEditActivity, idx)
                Toast.makeText(applicationContext, s("Đã xoá", "Deleted"), Toast.LENGTH_SHORT).show(); finish() }
        })
        add(cancel); add(save)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding((20 * d).toInt(), (20 * d).toInt(), (20 * d).toInt(), (8 * d).toInt())
            addView(head); addView(field); addView(row)
        }
        setContentView(box)
        window.setLayout((resources.displayMetrics.widthPixels * 0.92f).toInt(), WindowManager.LayoutParams.WRAP_CONTENT)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
        field.requestFocus()
    }
}
