package com.kxin.classtable.design

import org.junit.Assert.assertEquals
import org.junit.Test

class YohakuDefaultsTest {

    @Test
    fun `default accent is the documented ume hex`() {
        assertEquals("#C56473", YohakuDefaults.ACCENT_HEX)
        assertEquals(0xFFC56473L, YohakuDefaults.accentArgb)
    }
}
