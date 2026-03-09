package com.example.habittrackingapp.domain.util

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Unit tests for [StreakCalculator].
 */
class StreakCalculatorTest {

    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE

    @Test
    fun `calculateStreaks with no completions returns zeros`() {
        val result = StreakCalculator.calculateStreaks(emptyList())
        assertEquals(0, result.first)
        assertEquals(0, result.second)
    }

    @Test
    fun `calculateStreaks with consecutive days returns correct streaks`() {
        val today = LocalDate.now()
        val completions = listOf(
            today.format(formatter),
            today.minusDays(1).format(formatter),
            today.minusDays(2).format(formatter)
        )
        
        val result = StreakCalculator.calculateStreaks(completions)
        assertEquals(3, result.first)
        assertEquals(3, result.second)
    }

    @Test
    fun `calculateStreaks with a gap returns zero current streak`() {
        val today = LocalDate.now()
        val completions = listOf(
            today.minusDays(2).format(formatter),
            today.minusDays(3).format(formatter)
        )
        
        val result = StreakCalculator.calculateStreaks(completions)
        assertEquals(0, result.first)
        assertEquals(2, result.second)
    }

    @Test
    fun `calculateStreaks with multiple segments returns correct longest streak`() {
        val today = LocalDate.now()
        val completions = listOf(
            today.format(formatter),
            today.minusDays(1).format(formatter),
            // gap
            today.minusDays(4).format(formatter),
            today.minusDays(5).format(formatter),
            today.minusDays(6).format(formatter),
            today.minusDays(7).format(formatter)
        )
        
        val result = StreakCalculator.calculateStreaks(completions)
        assertEquals(2, result.first)
        assertEquals(4, result.second)
    }
}
