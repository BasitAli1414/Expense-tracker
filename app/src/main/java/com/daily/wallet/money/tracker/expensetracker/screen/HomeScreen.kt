package com.daily.wallet.money.tracker.expensetracker.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.daily.wallet.money.tracker.expensetracker.R
import com.daily.wallet.money.tracker.expensetracker.custom.widget.ExpenseText
import com.daily.wallet.money.tracker.expensetracker.ui.theme.IncomeText
import com.daily.wallet.money.tracker.expensetracker.ui.theme.Zinic
import com.daily.wallet.money.tracker.expensetracker.util.DoubleAmountFormatter
import com.daily.wallet.money.tracker.expensetracker.util.GetGreeting
import com.daily.wallet.money.tracker.expensetracker.viewmodels.HomeScreenViewModel
import com.daily.wallet.money.tracker.expensetracker.viewmodels.HomeViewModelFactory

@Composable
fun HomeScreen(navController: NavController) {

    val viewModel: HomeScreenViewModel =
        HomeViewModelFactory(LocalContext.current).create(HomeScreenViewModel::class.java)

    Surface(modifier = Modifier.fillMaxSize()) {

        ConstraintLayout(modifier = Modifier.fillMaxSize()) {
            val (nameRow, list, card, topBar, addBtn) = createRefs()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(topBar) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }) {
                Image(
                    painter = painterResource(R.drawable.top_style_bg), contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter),
                    contentScale = ContentScale.FillBounds
                )
                Image(
                    painter = painterResource(R.drawable.top_text_back_bg),
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.TopStart)
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .systemBarsPadding()
                    .padding(top = 30.dp, start = 16.dp, end = 16.dp)
                    .constrainAs(nameRow) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }) {
                Column {
                    ExpenseText(GetGreeting.getGreeting(), color = Color.White, fontSize = 18.sp)
                    ExpenseText(
                        "Basit Ali",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Image(
                    painter = painterResource(R.drawable.ic_notification_with_dot),
                    contentDescription = null,
                    modifier = Modifier.align(alignment = Alignment.CenterEnd)
                        .clickable(onClick = {
                            navController.navigate("/notification")
                        })
                )
            }

            val state = viewModel.expenses.collectAsState(initial = emptyList())
            val expense = viewModel.getTotalExpenses(state.value)
            val income = viewModel.getTotalIncome(state.value)
            val balance = viewModel.getBalance(state.value)

            BalanceCard(modifier = Modifier.systemBarsPadding().constrainAs(card) {
                top.linkTo(nameRow.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }, expense, income, balance)

            TransactionsList(
                modifier = Modifier
                    .padding(bottom = 8.dp).systemBarsPadding()
                    .constrainAs(list) {
                        top.linkTo(card.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        height = Dimension.fillToConstraints
                    }, state.value, navController, true
            )

            FloatingActionButton(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(bottom = 16.dp, end = 30.dp)
                    .constrainAs(addBtn) {
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                    },
                onClick = {
                    navController.navigate("/add")
                },
                shape = CircleShape,
                containerColor = Zinic
            ) {
                Icon(
                    painterResource(R.drawable.ic_plus_btn),
                    "Add",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

        }

    }
}

@Composable
fun BalanceCard(modifier: Modifier, expense: Double, income: Double, balance: Double) {

    var showHide by remember { mutableStateOf(0) }

    Card(
        modifier = modifier
            .padding(top = 20.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
            .fillMaxWidth()
            .height(220.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Zinic // your custom color
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 30.dp
        )
    ) {

        Column(
            modifier = Modifier
                .padding(top = 24.dp, start = 20.dp, end = 20.dp, bottom = 25.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F)
            ) {
                Column() {
                    ExpenseText(
                        text = "Total Balance",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    ExpenseText(
                        text = DoubleAmountFormatter.format(balance),
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
//                Image(
//                    painter = if (showHide==1) painterResource(R.drawable.hide) else painterResource(R.drawable.view),
//                    contentDescription = null,
//                    modifier = Modifier
//                        .align(alignment = Alignment.TopEnd)
//                        .padding(end = 8.dp)
//                        .size(28.dp)
//                        .clickable(onClick = {
//                            if (showHide==0){
//                                showHide = 1
//                            }else{
//                                showHide = 0
//                            }
//                        }),
//                    colorFilter = ColorFilter.tint(Color.White)
//                )
            }

            Box(modifier = Modifier.fillMaxWidth()) {
                CardRowItem(
                    modifier = modifier.align(Alignment.CenterStart),
                    title = "Income",
                    amount = DoubleAmountFormatter.format(income),
                    icon = R.drawable.ic_income
                )
                CardRowItem(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    title = "Expenses",
                    amount = DoubleAmountFormatter.format(expense),
                    icon = R.drawable.ic_expenses
                )
            }
        }

    }

}

@Composable
fun CardRowItem(modifier: Modifier, title: String, amount: String, icon: Int) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(icon),
                contentDescription = null
            )
            ExpenseText(
                text = title,
                color = IncomeText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(start = 8.dp)
            )

        }
        ExpenseText(
            text = amount,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .padding(top = 6.dp)
                .align(Alignment.End)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
