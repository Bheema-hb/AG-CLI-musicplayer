package com.sonymusic.app.presentation.util

import org.junit.Assert.assertEquals
import org.junit.Test

class FormatUtilsTest {

    @Test
    fun formatMinSec_zeroOrNegative_returnsDefault() {
        assertEquals("0:00", 0L.formatMinSec())
        assertEquals("0:00", (-500L).formatMinSec())
    }

    @Test
    fun formatMinSec_validMilliseconds_formatsCorrectly() {
        assertEquals("0:45", 45000L.formatMinSec())
        assertEquals("3:30", 210000L.formatMinSec())
        assertEquals("10:05", 605000L.formatMinSec())
    }
}
