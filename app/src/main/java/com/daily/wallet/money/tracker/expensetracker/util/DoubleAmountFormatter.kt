package com.daily.wallet.money.tracker.expensetracker.util

import java.math.RoundingMode
import java.text.DecimalFormat

object DoubleAmountFormatter {


    private val df = DecimalFormat("#,##0.00").apply {
        roundingMode = RoundingMode.HALF_UP
    }

    fun format(amount: Double): String {
        return df.format(amount)
    }

}