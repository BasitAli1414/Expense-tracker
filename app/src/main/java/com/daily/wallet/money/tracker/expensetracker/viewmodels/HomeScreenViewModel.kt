package com.daily.wallet.money.tracker.expensetracker.viewmodels

import androidx.lifecycle.ViewModel
import com.daily.wallet.money.tracker.expensetracker.data.dao.ExpenseDao
import com.daily.wallet.money.tracker.expensetracker.data.model.ExpenseEntity

class HomeScreenViewModel(dao: ExpenseDao) : ViewModel() {

    val expenses = dao.getAllExpense()

    val notifications = dao.getNotifications()

    fun getBalance(list: List<ExpenseEntity>): Double {
        var total = 0.0
        list.forEach {
            if (it.type == "Income") {
                total += it.amount
            } else {
                total -= it.amount
            }
        }
        return total
    }

    fun getTotalExpenses(list: List<ExpenseEntity>): Double {
        var total = 0.0
        list.forEach {
            if (it.type == "Expense") {
                total += it.amount
            }
        }
        return total
    }

    fun getTotalIncome(list: List<ExpenseEntity>): Double {
        var total = 0.0
        list.forEach {
            if (it.type == "Income") {
                total += it.amount
            }
        }
        return total
    }

}