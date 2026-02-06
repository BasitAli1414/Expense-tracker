package com.daily.wallet.money.tracker.expensetracker.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object FormatTimestamp {
    fun formatTimestamp(time: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).apply {
            timeZone = TimeZone.getDefault() // Explicitly set timezone
        }
        val formatted = sdf.format(Date(time))

        // Capitalize AM/PM
        val parts = formatted.split(" ")
        val amPm = parts.last().uppercase(Locale.getDefault())
        return parts.dropLast(1).joinToString(" ") + " " + amPm
    }
}