package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The keyboard's colour themes (KeyboardThemes). */
class KeyboardThemesTests {
    @Test fun idsAreUniqueAndNeverAuto() {
        val ids = KeyboardThemes.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(KeyboardThemes.AUTO !in ids)
    }
    @Test fun unknownIdsFollowTheSystem() {
        assertNull(KeyboardThemes.byId(KeyboardThemes.AUTO))
        assertNull(KeyboardThemes.byId(null))
        assertNull(KeyboardThemes.byId("no-such-theme"))
        assertEquals("blue", KeyboardThemes.byId("blue")?.id)
    }
    @Test fun keysStandOutFromTheBackground() {
        for (t in KeyboardThemes.all) assertTrue(t.id, t.background != t.key)
    }
}
