package com.daily.wallet.money.tracker.expensetracker.screen

import android.content.Context
import android.graphics.Paint
import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.daily.wallet.money.tracker.expensetracker.R
import com.daily.wallet.money.tracker.expensetracker.custom.widget.ExpenseText
import com.daily.wallet.money.tracker.expensetracker.data.model.ExpenseEntity
import com.daily.wallet.money.tracker.expensetracker.ui.theme.Zinic
import com.daily.wallet.money.tracker.expensetracker.util.CategoryUtil
import com.daily.wallet.money.tracker.expensetracker.util.formatExpenseDate
import com.daily.wallet.money.tracker.expensetracker.viewmodels.AddExpenseViewModel
import com.daily.wallet.money.tracker.expensetracker.viewmodels.AddExpenseViewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.util.Calendar

@Composable
fun AddExpenseScreen(navController: NavController) {


    val context = LocalContext.current
    val viewModel = AddExpenseViewModelFactory(context).create(AddExpenseViewModel::class.java)

    val coroutineScope = rememberCoroutineScope()

    var isLoading by remember { mutableStateOf(false) }


    Surface(modifier = Modifier.fillMaxSize()) {
        ConstraintLayout(modifier = Modifier.fillMaxSize().systemBarsPadding()) {
            val (nameRow, list, card, topBar) = createRefs()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(topBar) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }) {
                Image(
                    painter = painterResource(R.drawable.top_style_bg),
                    contentDescription = null,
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
                    "Add Expense",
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
            CardAdd(
                context, modifier = Modifier.constrainAs(card) {
                    top.linkTo(nameRow.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                },
                onAddExpense = { expenseData ->
                    coroutineScope.launch {

                        isLoading = true

                        if (viewModel.addExpense(expenseData)) {
                            delay(1000) // Optional smooth transition
                            isLoading = false
                            navController.popBackStack()
                        } else {
                            isLoading = false
                            // Show error message
                        }
                    }
                }
            )
        }
        LoadingDialog(
            isLoading = isLoading,
            message = "Saving expense..."
        )
    }
}

@Composable
fun CardAdd(
    context: Context,
    modifier: Modifier,
    onAddExpense: (ExpenseEntity) -> Unit
) {
    var name by remember {
        mutableStateOf("")
    }
    var amount by remember {
        mutableStateOf("")
    }
    var date by remember {
        mutableStateOf(0L)
    }
    var category by remember {
        mutableStateOf("")
    }
    var dateDialogVisibility by remember {
        mutableStateOf(false)
    }

    val typeOptions = remember { listOf("Income", "Expense") }

    var type by remember { mutableStateOf(typeOptions.first()) }


    Card(
        modifier = modifier
            .padding(top = 60.dp)
            .fillMaxWidth()
            .padding(top = 4.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 16.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp, start = 20.dp, end = 20.dp, bottom = 30.dp)
                .verticalScroll(rememberScrollState())
        ) {

            //Name
            TextFieldHeader(modifier = Modifier.padding(top = 24.dp), "Title")
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { ExpenseText("Enter Title", color = Color(0x66000000)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Zinic,
                    unfocusedBorderColor = Color(0x66000000),
                    errorBorderColor = Color.Red
                ),
                shape = RoundedCornerShape(8.dp),
                trailingIcon = {
                    if (name.isNotEmpty()) {
                        ExpenseText(
                            text = "Clear",
                            color = Zinic,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clickable(onClick = {
                                    name = ""
                                })
                        )
                    }
                })

            //Amount
            TextFieldHeader(modifier = Modifier.padding(top = 24.dp), "AMOUNT")
            OutlinedTextField(
                value = amount,
                onValueChange = { input ->
                    if (input.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        amount = input
                    }
                },
                placeholder = { ExpenseText("Enter Amount", color = Color(0x66000000)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Zinic,
                    unfocusedBorderColor = Color(0x66000000),
                    errorBorderColor = Color.Red
                ),
                shape = RoundedCornerShape(8.dp),
                trailingIcon = {
                    if (amount.isNotEmpty()) {
                        ExpenseText(
                            text = "Clear",
                            color = Zinic,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clickable(onClick = {
                                    amount = ""
                                })
                        )
                    }
                })

            //Date
            TextFieldHeader(modifier = Modifier.padding(top = 24.dp), "DATE")
            OutlinedTextField(
                value = if (date == 0L) "" else formatExpenseDate(date),
                onValueChange = {},
                placeholder = { ExpenseText("Select Date", color = Color(0x66000000)) },
                enabled = false,
                textStyle = TextStyle(color = Color.Black),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .clickable { dateDialogVisibility = true },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Zinic,
                    unfocusedBorderColor = Color(0x66000000),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    disabledBorderColor = Color(0x66000000)
                ),
                shape = RoundedCornerShape(8.dp),
                trailingIcon = {
                    if (date != 0L) {
                        IconButton(onClick = { dateDialogVisibility = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_calendar),
                                contentDescription = null,
                                tint = Color(0xff888888)
                            )
                        }
                    }
                })

            //Type DropDown
            TextFieldHeader(modifier = Modifier.padding(top = 24.dp), "TYPE")
            ExpenseDropDown(
                list = typeOptions, selectedItem = type,
                onItemSelected = {
                    type = it
                    category = ""
                }
            )

            //Category DropDown
            TextFieldHeader(modifier = Modifier.padding(top = 24.dp), "CATEGORY")
            ExpenseDropDown(
                CategoryUtil.getList(type).toMutableStateList(),
                selectedItem = category,
                onItemSelected = { category = it }
            )

            Button(
                onClick = {

                    if (name.isEmpty()) {
                        Toast.makeText(context, "Please fill title", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (date == 0L) {
                        Toast.makeText(context, "Please select date", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (amount.isEmpty()) {
                        Toast.makeText(context, "Please fill amount", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (category.isEmpty()) {
                        Toast.makeText(context, "Please select category", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (name.isNotEmpty() && date != 0L && amount.isNotEmpty() && category.isNotEmpty()) {
                        val model = ExpenseEntity(
                            id = null,
                            name = name,
                            category = category,
                            type = type,
                            currency = "$",
                            date = date,
                            amount = amount.toDoubleOrNull() ?: 0.0
                        )


                        onAddExpense(model)
                        // Add the LoadingDialog in your composable

                    } else {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = Zinic, contentColor = Zinic
                ), modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
            ) {
                ExpenseText(text = "Add", color = Color.White, fontSize = 14.sp, modifier = Modifier.align(Alignment.CenterVertically), textAlign = TextAlign.Center)
            }
        }

        if (dateDialogVisibility) {
            ExpenseDatePickerDialog(onDateSelected = {
                date = it
                dateDialogVisibility = false
            }, onDismiss = { dateDialogVisibility = false })
        }
    }
}

@Composable
private fun TextFieldHeader(
    modifier: Modifier = Modifier,
    title: String,
    color: Color = Color.Black,
    fontSize: TextUnit = 14.sp,
    fontWeight: FontWeight = FontWeight.Normal
) {
    ExpenseText(
        text = title,
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        modifier = modifier
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExpenseDatePickerDialog(
    onDateSelected: (date: Long) -> Unit,
    onDismiss: () -> Unit
) {
    val todayMillis = remember {
        Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                val selected = datePickerState.selectedDateMillis ?: todayMillis

                // Combine selected date with current time
                val combinedMillis = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    // Android O and above
                    val selectedDate = Instant.ofEpochMilli(selected)
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()

                    // Get current time
                    val currentTime = LocalTime.now()

                    // Combine date + current time
                    val combinedDateTime = LocalDateTime.of(selectedDate, currentTime)

                    // Convert to millis in system timezone
                    combinedDateTime
                        .atZone(ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli()
                } else {
                    // Pre-Android O
                    val now = Calendar.getInstance()
                    val selectedCalendar = Calendar.getInstance().apply {
                        timeInMillis = selected
                        // Set current time (hour, minute, second)
                        set(Calendar.HOUR_OF_DAY, now.get(Calendar.HOUR_OF_DAY))
                        set(Calendar.MINUTE, now.get(Calendar.MINUTE))
                        set(Calendar.SECOND, now.get(Calendar.SECOND))
                        set(Calendar.MILLISECOND, now.get(Calendar.MILLISECOND))
                    }
                    selectedCalendar.timeInMillis
                }

                onDateSelected(combinedMillis)
            }) {
                ExpenseText("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                ExpenseText("Cancel")
            }
        },
    ) {
        DatePicker(
            state = datePickerState,
            colors = DatePickerDefaults.colors(
                containerColor = Color.White,  // Dialog background
                selectedDayContainerColor = Zinic,  // Selected date circle
                todayContentColor = Zinic,  // Today's date text color
                todayDateBorderColor = Zinic,  // Today's date border
                selectedDayContentColor = Color.White,  // Selected date text
                headlineContentColor = Color.Black,  // Month/Year text
                weekdayContentColor = Color.Gray,  // S M T W T F S
                dayContentColor = Color.Black,  // Regular date numbers
                currentYearContentColor = Zinic,  // Current year in year picker
                selectedYearContainerColor = Zinic,  // Selected year background
                selectedYearContentColor = Color.White

            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseDropDown(
    list: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = selectedItem,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .padding(top = 8.dp),
            readOnly = true,
            placeholder = { ExpenseText("Select", color = Color(0x66000000)) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Zinic,
                unfocusedIndicatorColor = Color(0x66000000),
                disabledTextColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                cursorColor = Zinic
            ),
            shape = RoundedCornerShape(8.dp),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            })

        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { }) {
            list.forEach {
                DropdownMenuItem(text = { ExpenseText(it) }, onClick = {
                    onItemSelected(it)
                    expanded = false
                })
            }
        }
    }


}


@Preview(showBackground = true)
@Composable
fun AddExpenseScreenPreview() {
    AddExpenseScreen(rememberNavController())
}