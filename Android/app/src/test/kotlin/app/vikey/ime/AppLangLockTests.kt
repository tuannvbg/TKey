package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AppLangLockTests {
    @Test fun roundTrip() {
        val m = mapOf("com.zing.zalo" to 1, "com.termux" to 0)
        assertEquals(m, AppLangLock.parse(AppLangLock.encode(m)))
    }
    @Test fun badLinesAreDropped() {
        val s = "com.termux=0\nnot a package=1\ncom.zing.zalo=7\ncom.x.y=abc\n=1\ncom.ok.app=1"
        assertEquals(mapOf("com.termux" to 0, "com.ok.app" to 1), AppLangLock.parse(s))
    }
    @Test fun emptyAndNull() {
        assertEquals(emptyMap<String, Int>(), AppLangLock.parse(null))
        assertEquals(emptyMap<String, Int>(), AppLangLock.parse(""))
    }
    @Test fun aRowCyclesNoneVietnameseEnglishNone() {
        assertEquals(1, AppLangLock.next(null))
        assertEquals(0, AppLangLock.next(1))
        assertNull(AppLangLock.next(0))
    }
}
