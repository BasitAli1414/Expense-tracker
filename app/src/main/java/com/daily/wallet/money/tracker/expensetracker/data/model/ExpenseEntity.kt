package com.daily.wallet.money.tracker.expensetracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int?,
    val name: String,
    val category: String,
    val type: String,
    val currency: String,
    val date: Long,
    val amount: Double
)