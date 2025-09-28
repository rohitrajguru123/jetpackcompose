package com.example.jetpackcompose.repository

import android.util.Log
import com.example.jetpackcompose.model.Product
import com.example.jetpackcompose.network.RetrofitInstance

class ProductRepository {
    private val api = RetrofitInstance.api

    suspend fun getProducts(): List<Product>{
        return api.getProducts()
    }
}