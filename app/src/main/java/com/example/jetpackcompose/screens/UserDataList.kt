package com.example.jetpackcompose.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jetpackcompose.R
import com.example.jetpackcompose.model.SplitPayResponse
import com.example.jetpackcompose.model.SplitPayTransaction
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

private const val STATUS_IN_PROGRESS = "En curso"
private const val STATUS_COMPLETED = "Completadas"

@Composable
fun SplitPayScreen(navController: NavController) {
    val jsonString = """{
        "splitPayTransactions": [
            { "name": "Sirena Churchill","cuotaMensualAmount": "RD$5,914.00","cuotaPending": "5 de 6 cuotas","proximoPago": "30/08/2025","transactionStatus": "En curso","FechaSaldo": "","MontoTotalPagado": "" },
            { "name": "Megacentro","cuotaMensualAmount": "RD$3,200.00","cuotaPending": "2 de 3 cuotas","proximoPago": "05/09/2025","transactionStatus": "En curso","FechaSaldo": "","MontoTotalPagado": "" },
            { "name": "Ikea inc.","cuotaMensualAmount": "RD$7,800.00","cuotaPending": "3 de 5 cuotas","proximoPago": "07/11/2025","transactionStatus": "En curso","FechaSaldo": "","MontoTotalPagado": "" },
            { "name": "Sirena Churchill","cuotaMensualAmount": "RD$5,914.00","cuotaPending": "","proximoPago": "","transactionStatus": "Completadas","FechaSaldo": "09/06/2023","MontoTotalPagado": "RD$26,739.00" },
            { "name": "Megacentro","cuotaMensualAmount": "RD$428.00","cuotaPending": "","proximoPago": "","transactionStatus": "Completadas","FechaSaldo": "07/05/2023","MontoTotalPagado": "RD$3,193" },
            { "name": "JetBlue Airline","cuotaMensualAmount": "RD$416.00","cuotaPending": "","proximoPago": "","transactionStatus": "Completadas","FechaSaldo": "23/04/2023","MontoTotalPagado": "RD$3,350" }
        ]
    }""".trimIndent()

    val transactions = remember {
        Json { ignoreUnknownKeys = true }
            .decodeFromString<SplitPayResponse>(jsonString)
            .splitPayTransactions
    }

    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf(STATUS_IN_PROGRESS, STATUS_COMPLETED)

    val filteredList by remember(selectedTabIndex) {
        derivedStateOf {
            transactions.filter { it.transactionStatus == tabs[selectedTabIndex] }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestionar mi Split Pay") },
                backgroundColor = Color.White,
                contentColor = Color.Black
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Tabs
            TabRow(
                selectedTabIndex = selectedTabIndex,
                backgroundColor = Color.White
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTabIndex == index)
                                    colorResource(id = R.color.saffron)
                                else
                                    Color.Blue
                            )
                        }
                    )
                }
            }

            // Transactions list
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                items(
                    items = filteredList,
                    key = { it.name + it.cuotaMensualAmount + it.proximoPago }
                ) { item ->
                    TransactionItem(transaction = item)
                }
            }
        }
    }
}

@Composable
fun TransactionItem(transaction: SplitPayTransaction) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        TransactionItemHeader(transaction.name, transaction.transactionStatus)

        Spacer(modifier = Modifier.height(8.dp))

        val infoRows = getInfoRowsForTransaction(transaction)

        infoRows.forEachIndexed { index, (label, value) ->
            if (value.isNotBlank()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = label,
                        fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal
                    )
                    Text(
                        text = value,
                        fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal,
                        color = if (index == 0) Color.Blue else Color.Unspecified
                    )
                }
            }
        }

        Divider(modifier = Modifier.padding(vertical = 12.dp))
    }
}

@Composable
private fun TransactionItemHeader(name: String, status: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (status != STATUS_IN_PROGRESS) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = Color.Blue
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    color = Color.Blue
                )
            }
        } else {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )
        }

        Icon(
            imageVector = Icons.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = colorResource(id = R.color.saffron)
        )
    }
}

private fun getInfoRowsForTransaction(transaction: SplitPayTransaction): List<Pair<String, String>> {
    return when (transaction.transactionStatus) {
        STATUS_IN_PROGRESS -> listOf(
            "Cuota mensual:" to transaction.cuotaMensualAmount,
            "Cuotas pendientes:" to transaction.cuotaPending,
            "Próximo pago:" to transaction.proximoPago
        )
        STATUS_COMPLETED -> listOf(
            "Fecha saldo:" to transaction.FechaSaldo,
            "Cuota mensual:" to transaction.cuotaMensualAmount,
            "Monto total pagado:" to transaction.MontoTotalPagado
        )
        else -> emptyList()
    }
}
