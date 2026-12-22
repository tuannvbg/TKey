package app.vikey.ime

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The user's own emoji for words (UserEmoji), and that it wins over EmojiHints. */
class UserEmojiTests {
    @After fun reset() = UserEmoji.set(emptyMap())

    @Test fun keysAreOneOrTwoWords() {
        assertTrue(UserEmoji.validKey("bão"))
        assertTrue(UserEmoji.validKey("cảm ơn"))
        assertFalse(UserEmoji.validKey("một hai ba"))
        assertFalse(UserEmoji.validKey(""))
        assertFalse(UserEmoji.validKey("a,b"))
    }
    @Test fun normalisesTheKey() {
        assertEquals("bão", UserEmoji.norm("  Bão "))
        assertEquals("cảm ơn", UserEmoji.norm("Cảm   ƠN"))
    }
    @Test fun valuesAreShortAndWithoutSpaces() {
        assertTrue(UserEmoji.validValue("\uD83C\uDF00"))
        assertFalse(UserEmoji.validValue(""))
        assertFalse(UserEmoji.validValue("a b"))
    }
    @Test fun hintsPreferTheUsers() {
        assertNull(EmojiHints.lookup("bão"))
        UserEmoji.set(mapOf("bão" to "\uD83C\uDF00"))
        assertEquals("\uD83C\uDF00", EmojiHints.lookup("bão"))
        UserEmoji.set(mapOf("ok" to "\uD83D\uDC4D"))
        assertEquals("\uD83D\uDC4D", EmojiHints.lookup("ok"))   // over the built-in 👌
    }
    @Test fun twoWordKeysWorkWithoutAccents() {
        UserEmoji.set(mapOf("trời bão" to "\uD83C\uDF00"))
        assertEquals("\uD83C\uDF00", EmojiHints.lookup("troi bao"))
    }
    @Test fun listSearchesWordsWithoutAccents() {
        UserEmoji.set(mapOf("bão" to "\uD83C\uDF00", "mèo" to "\uD83D\uDC31", "điện thoại" to "\uD83D\uDCF1"))
        assertEquals(listOf("bão"), UserEmoji.list("bao").map { it.first })
        assertEquals(listOf("điện thoại"), UserEmoji.list("dien").map { it.first })
        assertEquals(3, UserEmoji.list().size)
    }
}
