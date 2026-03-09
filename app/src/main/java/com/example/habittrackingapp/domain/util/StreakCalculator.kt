package com.example.habittrackingapp.domain.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

/**
 * Utility class for calculating habit streaks and statistics.
 */
object StreakCalculator {
    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    /**
     * Calculates the current and longest streaks based on a list of completion dates.
     *
     * @param completions List of completion dates in ISO_LOCAL_DATE format (yyyy-MM-dd).
     * @return A pair where first is current streak and second is longest streak.
     */
    fun calculateStreaks(completions: List<String>): Pair<Int, Int> {
        if (completions.isEmpty()) return Pair(0, 0)

        val dates = completions.map { LocalDate.parse(it, dateFormatter) }
            .distinct()
            .sortedDescending()

        val today = LocalDate.now()
        val yesterday = today.minusDays(1)

        var currentStreak = 0
        var longestStreak = 0
        var tempStreak = 0

        // Check current streak starting from today or yesterday
        if (dates.isNotEmpty()) {
            val mostRecent = dates[0]
            if (mostRecent == today || mostRecent == yesterday) {
                currentStreak = 1
                var lastDate = mostRecent
                for (i in 1 until dates.size) {
                    if (ChronoUnit.DAYS.between(dates[i], lastDate) == 1L) {
                        currentStreak++
                        lastDate = dates[i]
                    } else {
                        break
                    }
                }
            }
        }

        // Calculate longest streak
        if (dates.isNotEmpty()) {
            tempStreak = 1
            longestStreak = 1
            var lastDate = dates[0]
            for (i in 1 until dates.size) {
                if (ChronoUnit.DAYS.between(dates[i], lastDate) == 1L) {
                    tempStreak++
                    lastDate = dates[i]
                } else {
                    longestStreak = maxOf(longestStreak, tempStreak)
                    tempStreak = 1
                    lastDate = dates[i]
                }
            }
            longestStreak = maxOf(longestStreak, tempStreak)
        }

        return Pair(currentStreak, longestStreak)
    }
}
