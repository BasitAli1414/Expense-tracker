package com.daily.wallet.money.tracker.expensetracker.util

import java.util.Calendar

object GetGreeting {

    fun getGreeting(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

        return when (hour) {
            in 5..11 -> "Good Morning"
            in 12..15 -> "Good Afternoon"
            in 16..18 -> "Good Evening"
            else -> "Good Night"
        }
    }
}