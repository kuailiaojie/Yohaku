package com.kxin.classtable.design

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OklchTest {

    @Test
    fun `lightness extremes are exact white and black`() {
        assertEquals(Color.White, Oklch.toColor(1f, 0.2f, 17f))
        assertEquals(Color.Black, Oklch.toColor(0f, 0.2f, 17f))
    }

    @Test
    fun `zero chroma produces a neutral gray`() {
        val color = Oklch.toColor(0.62f, 0f, 210f)
        assertEquals(color.red, color.green, 1e-6f)
        assertEquals(color.green, color.blue, 1e-6f)
    }

    @Test
    fun `requested chroma never leaves the sRGB gamut`() {
        for (lightness in listOf(0.42f, 0.62f, 0.74f, 0.87f)) {
            for (hue in 0 until 360 step 5) {
                val color = Oklch.toColor(lightness, 0.12f, hue.toFloat())
                assertTrue(
                    "L=$lightness H=$hue yielded ${color.red},${color.green},${color.blue}",
                    color.red in 0f..1f && color.green in 0f..1f && color.blue in 0f..1f,
                )
            }
        }
    }

    @Test
    fun `conversion is deterministic`() {
        val first = Oklch.toColor(0.87f, 0.058f, 20f)
        val second = Oklch.toColor(0.87f, 0.058f, 20f)
        assertEquals(first, second)
    }

    @Test
    fun `evenly spaced hues stay distinguishable`() {
        val colors = (0 until 12)
            .map { Oklch.toColor(0.87f, 0.058f, it * 30f) }
            .toSet()
        assertEquals(12, colors.size)
    }
}
