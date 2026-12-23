package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExcludedAppsTests {
    @Test fun packageNames() {
        assertTrue(ExcludedApps.valid("com.termux"))
        assertTrue(ExcludedApps.valid("com.supercell.clashofclans"))
        assertTrue(ExcludedApps.valid("org.example.app_2"))
        assertFalse(ExcludedApps.valid(""))
        assertFalse(ExcludedApps.valid("termux"))          // no dot
        assertFalse(ExcludedApps.valid("com..termux"))
        assertFalse(ExcludedApps.valid("com.termux "))     // a space
        assertFalse(ExcludedApps.valid("1com.termux"))
        assertFalse(ExcludedApps.valid("com.termux\nevil.app"))
    }

    @Test fun encodeAndParseRoundTrip() {
        val set = linkedSetOf("com.termux", "org.example.game")
        assertEquals(set, ExcludedApps.parse(ExcludedApps.encode(set)))
        assertEquals("com.termux\norg.example.game", ExcludedApps.encode(set))   // sorted
    }

    @Test fun parseSkipsNoiseAndNothing() {
        assertEquals(emptySet<String>(), ExcludedApps.parse(null))
        assertEquals(emptySet<String>(), ExcludedApps.parse(""))
        assertEquals(setOf("com.termux", "org.example.game"), ExcludedApps.parse(" com.termux \n\nnot a package\norg.example.game\ncom.termux"))
    }

    @Test fun mergeAddsOnlyNewValidNames() {
        val (merged, added) = ExcludedApps.merge(setOf("com.termux"), listOf("com.termux", "org.example.game", "bad", " org.example.other "))
        assertEquals(setOf("com.termux", "org.example.game", "org.example.other"), merged)
        assertEquals(2, added)
        assertEquals(0, ExcludedApps.merge(merged, listOf("com.termux")).second)
    }
}
