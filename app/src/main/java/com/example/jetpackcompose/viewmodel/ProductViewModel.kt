package com.example.jetpackcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcompose.model.Product
import com.example.jetpackcompose.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products : StateFlow<List<Product>> = _products

    init {
        fechProducts()

    }

    private fun fechProducts(){
        viewModelScope.launch {
            try {
                val response = repository.getProducts()
                _products.value = response

            }catch (e: Exception){

            }
        }
    }

}

