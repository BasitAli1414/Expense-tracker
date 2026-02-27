package com.daily.wallet.money.tracker.expensetracker.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import com.daily.wallet.money.tracker.expensetracker.R
import com.daily.wallet.money.tracker.expensetracker.custom.widget.ExpenseText
import com.daily.wallet.money.tracker.expensetracker.viewmodels.HomeScreenViewModel
import com.daily.wallet.money.tracker.expensetracker.viewmodels.HomeViewModelFactory
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun TransactionsDetailScreen(navController: NavController) {



    val viewModel: HomeScreenViewModel =
        HomeViewModelFactory(LocalContext.current).create(HomeScreenViewModel::class.java)

    val state = viewModel.expenses.collectAsState(initial = emptyList())


    Surface(modifier = Modifier.fillMaxSize()) {
        ConstraintLayout(modifier = Modifier.fillMaxSize()) {
            val (nameRow, list, topBar) = createRefs()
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
                    .padding(top = 60.dp, start = 16.dp, end = 16.dp)
                    .constrainAs(nameRow) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }) {

                Icon(
                    painter = painterResource(R.drawable.ic_back_btn),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .align(alignment = Alignment.CenterStart)
                        .background(shape = CircleShape, color = Color.Transparent)
                        .clickable(onClick = {
                            navController.popBackStack()
                        })

                )


                ExpenseText(
                    "Transactions History",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(alignment = Alignment.Center)
                )
//                Image(
//                    painter = painterResource(R.drawable.ic_3_dot_menu),
//                    contentDescription = null,
//                    modifier = Modifier.align(alignment = Alignment.CenterEnd)
//                )
            }

            Card(
                modifier = Modifier
                    .padding(top = 60.dp)
                    .fillMaxWidth()
                    .padding(top = 4.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
                    .systemBarsPadding()
                    .constrainAs(list) {
                        top.linkTo(nameRow.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        height = Dimension.fillToConstraints
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 16.dp
                )
            ) {
                TransactionsList(
                    modifier = Modifier
                        .padding(bottom = 8.dp), state.value, navController, false
                )
            }
        }
    }

}