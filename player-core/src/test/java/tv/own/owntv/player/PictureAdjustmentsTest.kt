package tv.own.owntv.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PictureAdjustmentsTest {

    @Test
    fun `neutral adjustments preserve the direct render path`() {
        assertTrue(PictureAdjustments().isNeutral)
    }

    @Test
    fun `any non-neutral control activates video processing`() {
        assertFalse(PictureAdjustments(brightness = 1).isNeutral)
        assertFalse(PictureAdjustments(contrast = -1).isNeutral)
        assertFalse(PictureAdjustments(saturation = 1).isNeutral)
    }

    @Test
    fun `values are clamped to mpv video control range`() {
        assertEquals(
            PictureAdjustments(brightness = 100, contrast = -100, saturation = 0),
            PictureAdjustments(brightness = 500, contrast = -500, saturation = 0).normalized(),
        )
    }
}
