package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TextToolsTests {
    @Test fun accentsComeOff() {
        assertEquals("Viet Nam", TextTools.removeAccents("Việt Nam"))
        assertEquals("Da Nang", TextTools.removeAccents("Đà Nẵng"))
        assertEquals("duong", TextTools.removeAccents("đường"))
    }
    @Test fun accentsComeOffFromLettersTypedAsBaseAndMark() {
        assertEquals("Viet", TextTools.removeAccents("Vie\u0323\u0302t"))
    }
    @Test fun titleCaseKeepsTheRestLower() {
        assertEquals("Việt Nam", TextTools.title("việt nam"))
        assertEquals("Hello World", TextTools.title("hELLO wORLD"))
        assertEquals("Một\nHai", TextTools.title("một\nhai"))
    }
    @Test fun lowerTextOffersTitleThenUpperAfterTheAccentFreeOne() {
        assertEquals(listOf("viet nam", "Việt Nam", "VIỆT NAM"), TextTools.options("việt nam"))
    }
    @Test fun upperTextWithAccentsOffersAccentFreeLowerTitle() {
        assertEquals(listOf("VIET NAM", "việt nam", "Việt Nam"), TextTools.options("VIỆT NAM"))
    }
    @Test fun aTitleCasedTextOffersAccentFreeUpperLower() {
        assertEquals(listOf("Viet Nam", "VIỆT NAM", "việt nam"), TextTools.options("Việt Nam"))
    }
    @Test fun upperPlainTextOffersLowerThenTitle() {
        assertEquals(listOf("hello world", "Hello World"), TextTools.options("HELLO WORLD"))
    }
    @Test fun mixedTextOffersTitleUpperLower() {
        assertEquals(listOf("Hello World", "HELLO WORLD", "hello world"), TextTools.options("hELLO wORLD"))
    }
    @Test fun aTitleCasedWordWithoutAccentsOffersUpperAndLower() {
        assertEquals(listOf("HELLO", "hello"), TextTools.options("Hello"))
    }
    @Test fun oneLowerLetterOffersOneCapital() {
        assertEquals(listOf("A"), TextTools.options("a"))
    }
    @Test fun noLettersNoOptions() {
        assertTrue(TextTools.options("123 +-").isEmpty())
        assertTrue(TextTools.options("").isEmpty())
    }
    @Test fun aSentenceStartWithAccentsOffersAccentFreeTitleUpper() {
        assertEquals(listOf("Bac ninh", "Bắc Ninh", "BẮC NINH"), TextTools.options("Bắc ninh"))
    }
}
