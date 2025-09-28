package com.example.jetpackcompose.model

import kotlinx.serialization.Serializable

@Serializable
data class SplitPayResponse(
    val splitPayTransactions: List<SplitPayTransaction>
)