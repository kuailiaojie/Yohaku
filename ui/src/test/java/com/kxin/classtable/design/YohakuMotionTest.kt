package com.kxin.classtable.design

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class YohakuMotionTest {

    @Test
    fun `stagger delay grows linearly from the first item`() {
        assertEquals(0, YohakuMotion.staggerDelay(0))
        assertEquals(YohakuMotion.stagger, YohakuMotion.staggerDelay(1))
        assertEquals(YohakuMotion.stagger * 4, YohakuMotion.staggerDelay(4))
        assertEquals(20, YohakuMotion.staggerDelay(2, stepMs = 10))
    }

    @Test
    fun `documented duration scale stays ordered`() {
        assertTrue(YohakuMotion.durFast < YohakuMotion.durBase)
        assertTrue(YohakuMotion.durBase < YohakuMotion.durSlow)
        assertTrue(YohakuMotion.durSlow < YohakuMotion.durXSlow)
    }
}
