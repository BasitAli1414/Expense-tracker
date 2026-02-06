package com.daily.wallet.money.tracker.expensetracker.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.daily.wallet.money.tracker.expensetracker.custom.widget.ExpenseText
import com.daily.wallet.money.tracker.expensetracker.data.model.ExpenseEntity
import com.daily.wallet.money.tracker.expensetracker.ui.theme.SeeAllText
import com.daily.wallet.money.tracker.expensetracker.ui.theme.TransactionsText
import com.daily.wallet.money.tracker.expensetracker.util.GetExpenseCategoryIcon

@Composable
fun TransactionsList(
    modifier: Modifier,
    list: List<ExpenseEntity>,
    navController: NavController,
    isHomeScreen: Boolean
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, start = 16.dp, end = 16.dp)
    ) {

        if (isHomeScreen) {
            Row {
                ExpenseText(
                    text = "Transactions History",
                    color = TransactionsText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                ExpenseText(
                    text = "See all",
                    color = SeeAllText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable(onClick = {
                        navController.navigate("/transaction_detail")
                    })
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        LazyColumn(
            modifier = modifier.fillMaxWidth()
        ) {

            items(list) { item ->
                TransactionsItem(
                    modifier = Modifier,
                    item.name,
                    item.date,
                    item.amount,
                    item.currency,
                    item.type,
                    icon = GetExpenseCategoryIcon.getIcon(item.category.toString()),
                    isHomeScreen
                )
            }

        }

    }

}