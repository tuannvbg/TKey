package app.vikey.ime

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IdiomsTests {
    private fun phrases(vararg p: String) = Idioms.set(p.map { it.split(' ') })
    @After fun reset() = Idioms.set(emptyList())

    @Test fun restOfAPhraseAfterItsFirstWord() {
        phrases("mưa dầm thấm lâu", "mưa thuận gió hòa")
        assertEquals(listOf("dầm thấm lâu", "thuận gió hòa"), Idioms.rest(listOf("mưa"), 2))
        assertEquals(listOf("dầm thấm lâu"), Idioms.rest(listOf("mưa"), 1))
    }
    @Test fun twoWordsTypedNarrowTheMatch() {
        phrases("mưa dầm thấm lâu", "mưa thuận gió hòa")
        assertEquals(listOf("thấm lâu"), Idioms.rest(listOf("trời", "mưa", "dầm"), 2))
    }
    @Test fun aTooCommonFirstWordOffersNothingUnlessTwoWordsMatch() {
        phrases("ăn a b", "ăn c d", "ăn e f", "ăn g h", "ăn i j", "ăn k l")
        assertTrue(Idioms.rest(listOf("ăn"), 1).isEmpty())
        assertEquals(listOf("b"), Idioms.rest(listOf("ăn", "a"), 1))
    }
    @Test fun aFinishedPhraseOffersNothing() {
        phrases("mưa dầm")
        assertTrue(Idioms.rest(listOf("mưa", "dầm"), 1).isEmpty())
    }
    @Test fun secondWordsThatOnlyJoinOthersAreSkipped() {
        assertFalse(Idioms.goodSecond("làm"))
        assertFalse(Idioms.goodSecond("a"))
        assertTrue(Idioms.goodSecond("gió"))
    }
    @Test fun phrasesNeedTwoToTwelveWords() {
        assertTrue(Idioms.valid("mưa dầm"))
        assertFalse(Idioms.valid("mưa"))
        assertFalse(Idioms.valid("mưa, gió"))
        assertFalse(Idioms.valid((1..13).joinToString(" ") { "a" }))
        assertEquals("mưa dầm thấm lâu", Idioms.norm("  Mưa  DẦM thấm lâu "))
    }
    @Test fun searchIgnoresAccentsAndWorksOnTheBuiltInList() {
        phrases("mưa dầm thấm lâu", "gieo gió gặt bão")
        assertEquals(listOf("gieo gió gặt bão"), Idioms.entries("gat bao").map { it.first })
        assertEquals(2, Idioms.entries().size)
    }
    @Test fun matchSaysHowManyTypedWordsMatched() {
        phrases("có chí thì nên", "có làm mới có ăn")
        assertEquals(2 to listOf("thì nên"), Idioms.match(listOf("có", "chí"), 1))
        assertEquals(1, Idioms.match(listOf("có"), 2).first)
        assertEquals(0 to emptyList<String>(), Idioms.match(listOf("xin"), 1))
    }
}
