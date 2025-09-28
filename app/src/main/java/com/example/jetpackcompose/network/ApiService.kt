package com.example.jetpackcompose.network

import com.example.jetpackcompose.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts() : List<Product>
}