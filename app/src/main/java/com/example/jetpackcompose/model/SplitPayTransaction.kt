package com.example.jetpackcompose.model

import kotlinx.serialization.Serializable

@Serializable
data class SplitPayTransaction(
    val name: String,
    val cuotaMensualAmount: String,
    val cuotaPending: String,
    val proximoPago: String,
    val transactionStatus: String,
    val FechaSaldo: String,
    val MontoTotalPagado: String
)


