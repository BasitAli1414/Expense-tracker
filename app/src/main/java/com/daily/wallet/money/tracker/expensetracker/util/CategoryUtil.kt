package com.daily.wallet.money.tracker.expensetracker.util

object CategoryUtil {

    fun getList(type: String): List<String> {
        return if (type == "Income" || type.isEmpty()) {
            getIncomeCategories()
        } else {
            getExpenseCategories()
        }
    }

    fun getIncomeCategories(): List<String> {
        return listOf(
            "Salary",
            "Business",
            "Freelance",
            "Upwork",
            "YouTube",
            "Paypal",
            "Other"
        )
    }

    fun getExpenseCategories(): List<String> {
        return listOf(
            "Food",
            "Rent",
            "Transport",
            "Transfer",
            "Shopping",
            "Bills",
            "Health",
            "Education",
            "Entertainment",
            "Savings",
            "Loan",
            "Gifts",
            "Other"
        )
    }
}
