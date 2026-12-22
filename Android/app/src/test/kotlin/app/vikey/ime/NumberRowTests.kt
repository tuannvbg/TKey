package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The optional number row: one more row of keys, never in landscape or under the emoji search. */
class NumberRowTests {
    private fun withRow(on: Boolean, body: () -> Unit) {
        val was = KeyboardView.numberRowOn
        KeyboardView.numberRowOn = on
        try { body() } finally { KeyboardView.numberRowOn = was }
    }

    @Test fun adds_one_row_of_height() {
        var off = 0f; var on = 0f
        withRow(false) { off = KeyboardView.keyboardHeight(false) }
        withRow(true) { on = KeyboardView.keyboardHeight(false) }
        assertEquals(KeyboardView.metrics(false).pitch, on - off, 0.001f)
    }

    @Test fun landscape_phones_keep_their_height() {
        var off = 0f; var on = 0f
        withRow(false) { off = KeyboardView.keyboardHeight(true) }
        withRow(true) { on = KeyboardView.keyboardHeight(true) }
        assertEquals(off, on, 0.001f)
    }

    @Test fun shown_only_when_on_and_upright() {
        withRow(true) { assertTrue(KeyboardView.numberRowShown(false)); assertFalse(KeyboardView.numberRowShown(true)) }
        withRow(false) { assertFalse(KeyboardView.numberRowShown(false)) }
    }
}
