package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class UserWordsTests {
    @Test fun aWordTypedOnceIsNotOffered() {
        val s = UserWordStore(null)
        s.learn(null, "banana", 100)
        assertTrue(s.completions("ban", null, 3, 100).isEmpty())
        s.learn(null, "banana", 100)
        assertEquals(listOf("banana"), s.completions("ban", null, 3, 100))
    }

    @Test fun vietnameseWordsAndCompletionsLeaveTheTypedPrefixOut() {
        val s = UserWordStore(null)
        repeat(3) { s.learn("xin", "chào", 100) }
        assertEquals(listOf("chào"), s.completions("ch", "xin", 3, 100))
        assertTrue(s.completions("chào", "xin", 3, 100).isEmpty())
    }

    @Test fun nextWordsFollowWhatWasTypedAfterTheWord() {
        val s = UserWordStore(null)
        repeat(3) { s.learn("cảm", "ơn", 100) }
        repeat(2) { s.learn("cảm", "thấy", 100) }
        s.learn("cảm", "xúc", 100)
        assertEquals(listOf("ơn", "thấy"), s.next("cảm", 3, 100))
        assertTrue(s.next("không", 3, 100).isEmpty())
    }

    @Test fun recentWordsBeatOldOnesWithTheSameCount() {
        val s = UserWordStore(null)
        repeat(3) { s.learn(null, "banana", 1000) }
        repeat(3) { s.learn(null, "banoffee", 1200) }
        assertEquals(listOf("banoffee", "banana"), s.completions("ban", null, 2, 1200))
    }

    @Test fun theWordBeforeBreaksATie() {
        val s = UserWordStore(null)
        repeat(2) { s.learn(null, "alpha", 100) }
        repeat(2) { s.learn("good", "almost", 100) }
        assertEquals("almost", s.completions("al", "good", 2, 100).first())
    }

    @Test fun numbersLinksAndCodesAreNotLearned() {
        val s = UserWordStore(null)
        repeat(3) { for (w in listOf("a", "abc123", "http://x", "x".repeat(30), "ab_cd")) s.learn(null, w, 100) }
        assertEquals(0, s.wordCount)
    }

    @Test fun clearForgetsEverything() {
        val s = UserWordStore(null)
        repeat(3) { s.learn("a", "hello", 100) }
        s.clear()
        assertEquals(0, s.wordCount)
        assertTrue(s.completions("he", null, 3, 100).isEmpty())
    }

    @Test fun whatWasLearnedComesBackFromTheFile() {
        val f = File.createTempFile("learned", ".tsv")
        try {
            val a = UserWordStore(f)
            repeat(3) { a.learn("xin", "chào", 100) }
            a.flush()
            val b = UserWordStore(f)
            b.load()
            assertEquals(listOf("chào"), b.completions("ch", "xin", 3, 100))
            assertEquals(listOf("chào"), b.next("xin", 3, 100))
            b.clear()
            assertTrue(!f.exists())
        } finally { f.delete() }
    }

    @Test fun exportThenImportCarriesTheWordsAndRepeatsChangeNothing() {
        val a = UserWordStore(null)
        repeat(3) { a.learn("xin", "chào", 100) }
        repeat(2) { a.learn("xin", "lỗi", 100) }
        val lines = a.exportLines()
        val b = UserWordStore(null)
        assertEquals(2, b.importLines(lines))
        assertEquals(listOf("chào", "lỗi"), b.next("xin", 3, 100))
        assertEquals(0, b.importLines(lines))
        assertEquals(2, b.wordCount)
        assertEquals(0, b.importLines(listOf("u\tabc123\t5\t1", "u\tok\tx\ty", "nonsense")))
    }

    @Test fun aNameTypedWithACapitalInsideSentencesIsOfferedWithIt() {
        val s = UserWordStore(null)
        repeat(3) { s.learn("lạng", "Thương", 100) }
        assertEquals(listOf("Thương"), s.completions("th", null, 3, 100))
        assertEquals(listOf("Thương"), s.next("lạng", 3, 100))
    }

    @Test fun aCapitalOnlyAtTheStartOfASentenceDoesNotMakeAWordAName() {
        val s = UserWordStore(null)
        repeat(3) { s.learn(null, "Chào", 100) }
        s.learn("à", "chào", 100)
        assertEquals(listOf("chào"), s.completions("ch", null, 3, 100))
    }

    @Test fun theCapitalSurvivesExportAndImport() {
        val a = UserWordStore(null)
        repeat(3) { a.learn("lạng", "Thương", 100) }
        val b = UserWordStore(null)
        b.importLines(a.exportLines())
        assertEquals(listOf("Thương"), b.completions("th", null, 3, 100))
        b.importLines(listOf("u\tthương\t5\t100"))   // a file from before capitals were kept
        assertEquals(listOf("Thương"), b.completions("th", null, 3, 100))
    }

    @Test fun listShowsTheMostTypedFirstAndFiltersByWhatWasTyped() {
        val s = UserWordStore(null)
        repeat(5) { s.learn(null, "chào", 100) }
        repeat(2) { s.learn(null, "chạy", 100) }
        s.learn(null, "banana", 100)
        assertEquals(listOf("chào", "chạy", "banana"), s.list("", 10, 100).map { it.first })
        assertEquals(listOf("chào" to 5), s.list("CHÀO", 10, 100))
        assertEquals(listOf("banana"), s.list("an", 1, 100).map { it.first })
    }

    @Test fun removeForgetsTheWordAndEveryPairItIsIn() {
        val s = UserWordStore(null)
        repeat(3) { s.learn("xin", "chào", 100) }
        repeat(3) { s.learn("chào", "bạn", 100) }
        assertTrue(s.remove("Chào"))
        assertTrue(s.completions("ch", "xin", 3, 100).isEmpty())
        assertTrue(s.next("xin", 3, 100).isEmpty())
        assertTrue(s.next("chào", 3, 100).isEmpty())
        assertEquals(listOf("bạn"), s.list("", 10, 100).map { it.first })
        assertTrue(!s.remove("chào"))
    }
}
