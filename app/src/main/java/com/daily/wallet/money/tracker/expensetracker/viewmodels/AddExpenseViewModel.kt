package com.daily.wallet.money.tracker.expensetracker.viewmodels

import androidx.lifecycle.ViewModel
import com.daily.wallet.money.tracker.expensetracker.data.dao.ExpenseDao
import com.daily.wallet.money.tracker.expensetracker.data.model.ExpenseEntity

class AddExpenseViewModel(val dao: ExpenseDao) : ViewModel() {

    suspend fun addExpense(expenseEntity: ExpenseEntity): Boolean {

        return try {
            dao.insertExpense(expenseEntity)
            true
        } catch (ex: Throwable) {
            false

        }
    }
}