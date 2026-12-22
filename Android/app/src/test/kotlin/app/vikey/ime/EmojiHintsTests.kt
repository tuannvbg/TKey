package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

/** The words that bring up an emoji in the strip (EmojiHints). */
class EmojiHintsTests {
    @Test fun chatWords() {
        assertEquals("\uD83D\uDC4C", EmojiHints.lookup("ok"))
        assertNotNull(EmojiHints.lookup("nhà"))
    }
    @Test fun groupsOfWords() {
        assertEquals("\uD83D\uDE37", EmojiHints.lookup("ốm"))
        assertEquals("\uD83C\uDF54", EmojiHints.lookup("đồ ăn"))
        assertEquals("\uD83D\uDC37", EmojiHints.lookup("heo"))
    }
    @Test fun phrasesWorkWithoutAccents() {
        assertNotNull(EmojiHints.lookup("cảm ơn"))
        assertNotNull(EmojiHints.lookup("cam on"))
        assertNotNull(EmojiHints.lookup("viet nam"))
    }
    @Test fun plainWordsStayPlain() {
        assertNull(EmojiHints.lookup("nha"))   // not the house: "nha" is a particle
        assertNull(EmojiHints.lookup("mua"))   // not the rain: "mua" is to buy
        assertNull(EmojiHints.lookup("com"))   // not the rice: ".com"
        assertNull(EmojiHints.lookup("the"))
    }
}
