package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tìm ghi chú không phân biệt dấu và hoa thường (NotesStore.fold). */
class NotesSearchTests {
    @Test fun foldDropsAccents() {
        assertEquals("nguyen duc", NotesStore.fold("Nguyễn Đức"))
        assertEquals("so tai khoan", NotesStore.fold("Số tài khoản"))
    }
    @Test fun queryFindsAccentedText() {
        assertTrue(NotesStore.fold("Địa chỉ nhà: 12 Lê Lợi").contains(NotesStore.fold("dia chi")))
        assertTrue(NotesStore.fold("ABC xyz").contains(NotesStore.fold("c X")))
    }
}
