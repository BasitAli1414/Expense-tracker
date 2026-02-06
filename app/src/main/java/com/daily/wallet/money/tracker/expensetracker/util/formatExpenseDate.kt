package com.daily.wallet.money.tracker.expensetracker.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

//fun formatExpenseDate(timestamp: Long): String {
//    val now = Calendar.getInstance()
//    val date = Calendar.getInstance().apply {
//        timeInMillis = timestamp
//    }
//
//    return when {
//        isSameDay(now, date) -> "Today"
//        isYesterday(now, date) -> "Yesterday"
//        else -> {
//            val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
//            sdf.format(Date(timestamp))
//        }
//    }
//}

fun formatExpenseDate(timestamp: Long): String {
    val date = Calendar.getInstance().apply {
        timeInMillis = timestamp
    }

    // Format: "Mon, Jan 28, 2026"
    val sdf = SimpleDateFormat("EEE, MMM dd, yyyy", Locale.getDefault())
    return sdf.format(Date(timestamp))
}


fun isSameDay(cal1: Calendar, cal2: Calendar): Boolean {
    return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
            cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
}

fun isYesterday(now: Calendar, date: Calendar): Boolean {
    now.add(Calendar.DAY_OF_YEAR, -1)
    val result = isSameDay(now, date)
    now.add(Calendar.DAY_OF_YEAR, 1) // reset
    return result
}
