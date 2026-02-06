package com.daily.wallet.money.tracker.expensetracker.util

import com.daily.wallet.money.tracker.expensetracker.R

object GetExpenseCategoryIcon {

    fun getIcon(category: String): Int {

        return when (category) {
            // 💰 Income
            "Salary" -> R.drawable.ic_salary
            "Business" -> R.drawable.ic_business
            "Freelance" -> R.drawable.ic_freelance
            "Upwork" -> R.drawable.ic_upwork
            "YouTube" -> R.drawable.ic_youtube
            "Paypal" -> R.drawable.ic_paypal
            "Transfer" -> R.drawable.ic_transfer

            // 🏠 Expenses
            "Food" -> R.drawable.ic_food
            "Rent" -> R.drawable.ic_home
            "Transport" -> R.drawable.ic_transport
            "Shopping" -> R.drawable.ic_shopping
            "Bills" -> R.drawable.ic_bill
            "Health" -> R.drawable.ic_health
            "Education" -> R.drawable.ic_education
            "Entertainment" -> R.drawable.ic_entertainment
            "Savings" -> R.drawable.ic_savings
            "Loan" -> R.drawable.ic_loan
            "Gifts" -> R.drawable.ic_gift

            // ⚙️ Default
            "Other" -> R.drawable.ic_other

            else -> R.drawable.ic_other
        }
    }
}