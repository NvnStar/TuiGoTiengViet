package com.tuigo.ime

import kotlin.test.Test
import kotlin.test.assertEquals

class KeyboardRowFitTest {
    private val keyHeight = 56f
    private val gap = 6f
    private val padTop = 8f
    private val padBottom = 8f

    private fun fit(
        availableHeight: Float?,
        rowCount: Int = 5,
        measurementIsCurrent: Boolean = true,
    ): KeyboardRowFit = fitKeyboardRows(
        rowCount = rowCount,
        availableHeight = availableHeight,
        measurementIsCurrent = measurementIsCurrent,
        preferredKeyHeight = keyHeight,
        preferredGap = gap,
        preferredPadTop = padTop,
        preferredPadBottom = padBottom,
    )

    @Test
    fun staleFourRowHeightDoesNotSqueezeFiveRows() {
        val fourRowsNatural = padTop + padBottom + 4 * keyHeight + 3 * gap
        val result = fit(availableHeight = fourRowsNatural, measurementIsCurrent = false)

        assertEquals(keyHeight, result.keyHeight)
        assertEquals(gap, result.gap)
        assertEquals(padTop, result.padTop)
        assertEquals(padBottom, result.padBottom)
    }

    @Test
    fun naturalHeightKeepsPreferredMetrics() {
        val natural = padTop + padBottom + 5 * keyHeight + 4 * gap
        val result = fit(availableHeight = natural)

        assertEquals(keyHeight, result.keyHeight)
        assertEquals(gap, result.gap)
        assertEquals(padTop, result.padTop)
        assertEquals(padBottom, result.padBottom)
    }

    @Test
    fun constrainedCurrentMeasurementScalesEveryRowUniformly() {
        val available = 300f
        val result = fit(availableHeight = available)
        val total = result.padTop + result.padBottom + 5 * result.keyHeight + 4 * result.gap

        assertEquals(total, available, 0.01f)
        assertEquals(result.keyHeight / keyHeight, result.gap / gap, 0.0001f)
        assertEquals(result.padTop + result.padBottom, padTop + padBottom, 0.01f)
    }

    @Test
    fun unknownHeightKeepsPreferredMetrics() {
        val result = fit(availableHeight = null)

        assertEquals(keyHeight, result.keyHeight)
        assertEquals(gap, result.gap)
        assertEquals(padTop, result.padTop)
        assertEquals(padBottom, result.padBottom)
    }

    @Test
    fun nonPositiveRowCountKeepsPreferredMetrics() {
        val result = fit(rowCount = 0, availableHeight = 100f)

        assertEquals(keyHeight, result.keyHeight)
        assertEquals(gap, result.gap)
    }
}
