package com.example.jetpackcompose.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.jetpackcompose.viewmodel.FruitViewModel

@Composable
fun FruitLazyColumn(navController: NavHostController, viewModel: FruitViewModel = viewModel()) {
    val context = LocalContext.current
    val fruitsList = viewModel.fruitsList
    val selectedFruit = viewModel.selectedFruit
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        fruitsList.forEach { fruit ->
            FruitRow(
                fruit = fruit,
                onClick = { clickedFruit ->
                    viewModel.selectedFruit = clickedFruit
                    Toast.makeText(context, "Clicked: ${clickedFruit.name}", Toast.LENGTH_SHORT)
                        .show()
                }
            )
        }

        selectedFruit?.let {
            AlertDialog(
                onDismissRequest = { viewModel.selectedFruit = null },
                title = { Text(text = "Fruit Selected: ${it.name}") },
                text = { Text(text = "You selected: ${it.name}") },
                confirmButton = {
                    Text(
                        text = "OK",
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { viewModel.selectedFruit = null }
                    )
                }
            )
        }

        Text(
            text = "Rohit",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}


