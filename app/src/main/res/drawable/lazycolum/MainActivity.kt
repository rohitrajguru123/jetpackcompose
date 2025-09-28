package com.example.lazycolum

import android.R.attr.onClick
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



data class FruitModel(val name: String, val imageResId: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {

                FruitLazyColumn()

////                    FruitLazyRow()
            }
        }
    }
}


@Composable
fun FruitLazyColumn() {
    val fruitsList = listOf(
        FruitModel("Apple", R.drawable.apple),
        FruitModel("Banana", R.drawable.banana),
        FruitModel("Cherry", R.drawable.cherry),
        FruitModel("Date", R.drawable.date),
        FruitModel("Elderberry", R.drawable.elderberry),
        FruitModel("Apple", R.drawable.apple),
        FruitModel("Banana", R.drawable.banana),
        FruitModel("Cherry", R.drawable.cherry),
        FruitModel("Date", R.drawable.date),
        FruitModel("Elderberry", R.drawable.elderberry),
        FruitModel("Apple", R.drawable.apple),
        FruitModel("Banana", R.drawable.banana),
        FruitModel("Cherry", R.drawable.cherry),
        FruitModel("Date", R.drawable.date),
        FruitModel("Elderberry", R.drawable.elderberry),
        FruitModel("Apple", R.drawable.apple),
        FruitModel("Banana", R.drawable.banana),
        FruitModel("Cherry", R.drawable.cherry),
        FruitModel("Date", R.drawable.date),
        FruitModel("Elderberry", R.drawable.elderberry)
    )
    val context = LocalContext.current

    val scrollState = rememberScrollState()
    var selectedFruit by remember { mutableStateOf<FruitModel?>(null) }
    Column(
        modifier = Modifier.fillMaxWidth()
            .verticalScroll(scrollState)
        .padding(horizontal = 16.dp, vertical = 8.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        fruitsList.forEach { fruit ->
            FruitRow(fruit = fruit, onClick = {clickedFruit->
                selectedFruit = clickedFruit
                Toast.makeText(context, "Clicked: ${clickedFruit.name}", Toast.LENGTH_SHORT).show()

            })
        }
        selectedFruit?.let {
            AlertDialog(
                onDismissRequest = { selectedFruit = null },
                title = { Text(text = "Fruit Selected : ${selectedFruit!!.name}") },
                text = { Text(text = "You selected: ") },
                confirmButton = {
                    Text(
                        text = "OK",
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { selectedFruit = null }
                    )
                }
            )
        }

        Text( text = "Rohit",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black)
    }
}

@Composable
fun FruitRow(fruit: FruitModel,onClick:(FruitModel)-> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
        .clickable { onClick(fruit) },
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(Color(0xFF90CAF9))
                .padding(8.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = fruit.imageResId),
                contentDescription = fruit.name,
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = fruit.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}


//@Composable
//fun FruitLazyRow() {
//    val colorsList = listOf("Red", "Green", "Blue", "Yellow", "Purple")
//
//    LazyRow(
//        modifier = Modifier.fillMaxWidth(),
//        contentPadding = PaddingValues(horizontal = 16.dp),
//        horizontalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        items(colorsList) { colorName ->
//            Card(
//                modifier = Modifier.size(120.dp),
//                colors = CardDefaults.cardColors(containerColor = Color.Gray)
//            ) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text(text = colorName, fontSize = 18.sp, color = Color.White)
//                }
//            }
//        }
//    }
//}

@Preview(showBackground = true)
@Composable
fun PreviewFruitLazyColumn() {
    MaterialTheme {
        FruitLazyColumn()
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PreviewFruitLazyRow() {
//    MaterialTheme {
//        FruitLazyRow()
//    }
//}