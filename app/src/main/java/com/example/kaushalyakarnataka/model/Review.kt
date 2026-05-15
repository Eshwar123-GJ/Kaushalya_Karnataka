package com.example.kaushalyakarnataka.model

data class Review(
    val id: String = "",
    val workerId: String = "",
    val reviewerName: String = "",
    val feedback: String = "",
    val rating: Int = 0
)
