package com.example.jetpackcompose.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.jetpackcompose.R
import com.example.jetpackcompose.model.FruitModel

class FruitViewModel : ViewModel() {
    var selectedFruit by mutableStateOf<FruitModel?>(null)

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
        FruitModel("Elderberry", R.drawable.elderberry),
    )
}
