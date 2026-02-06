package com.daily.wallet.money.tracker.expensetracker.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.daily.wallet.money.tracker.expensetracker.data.ExpenseDataBase

class HomeViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(HomeScreenViewModel::class.java)) {
            val dao = ExpenseDataBase.getInstance(context).expenseDao()
            return HomeScreenViewModel(dao) as T
        }
        throw IllegalArgumentException("UnKnown View Model Class")
    }
}