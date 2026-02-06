package com.daily.wallet.money.tracker.expensetracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.daily.wallet.money.tracker.expensetracker.data.dao.ExpenseDao
import com.daily.wallet.money.tracker.expensetracker.data.model.ExpenseEntity
import com.daily.wallet.money.tracker.expensetracker.data.model.NotificationEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [ExpenseEntity::class, NotificationEntity::class], version = 2, exportSchema = false)
abstract class ExpenseDataBase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao

    companion object {
        const val DATABASE_NAME = "expense_db"

        @JvmStatic
        fun getInstance(context: Context): ExpenseDataBase {
            return Room.databaseBuilder(context, ExpenseDataBase::class.java, DATABASE_NAME)
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        InitBasicDataBase(context)
                    }

                    fun InitBasicDataBase(context: Context) {

                        CoroutineScope(Dispatchers.IO).launch {
                            val dao = getInstance(context).expenseDao()

                            val dummyNotification = NotificationEntity(
                                title = "App Update",
                                message = "Version 2.0 is now available!",
                                timestamp = System.currentTimeMillis(),
                                isRead = false
                            )

                            dao.insertNotification(dummyNotification)
                        }

                    }
                })
                .build()
        }
    }
}
