package com.example.second_hm_android.data

data class Calculation(
    val id: String,
    val total: Double,
    val tipPercent: Double,
    val people: Int,
    val tipAmount: Double,
    val totalWithTip: Double,
    val perPerson: Double
)
