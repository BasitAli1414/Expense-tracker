package com.daily.wallet.money.tracker.expensetracker.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daily.wallet.money.tracker.expensetracker.custom.widget.ExpenseText
import com.daily.wallet.money.tracker.expensetracker.ui.theme.DarkGreen
import com.daily.wallet.money.tracker.expensetracker.ui.theme.Gray
import com.daily.wallet.money.tracker.expensetracker.ui.theme.ImageBackground
import com.daily.wallet.money.tracker.expensetracker.ui.theme.TextRed
import com.daily.wallet.money.tracker.expensetracker.util.DoubleAmountFormatter
import com.daily.wallet.money.tracker.expensetracker.util.FormatTimestamp
import com.daily.wallet.money.tracker.expensetracker.util.formatExpenseDate

@Composable
fun TransactionsItem(
    modifier: Modifier,
    title: String,
    day: Long,
    amount: Double,
    currency: String,
    type: String,
    icon: Int,
    isHomeScreen: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(ImageBackground),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(34.dp, 30.dp)

            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp)
        ) {
            ExpenseText(
                text = title,
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            ExpenseText(
                text = if (isHomeScreen) {
                    formatExpenseDate(day)
                } else {
                    FormatTimestamp.formatTimestamp(day)
                },
                color = Gray,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        var textColor = DarkGreen
        var amountSymbol = "+"

        if (type == "Income") {
            textColor = DarkGreen
            amountSymbol = "+"
        } else {
            textColor = TextRed
            amountSymbol = "-"
        }

        ExpenseText(
            text = "$amountSymbol ${DoubleAmountFormatter.format(kotlin.math.abs(amount))}",
            color = textColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}