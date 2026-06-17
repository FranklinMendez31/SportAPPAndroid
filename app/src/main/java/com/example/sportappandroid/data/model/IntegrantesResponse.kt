package com.example.sportappandroid.data.model

data class IntegrantesResponse(
    val data: List<Integrante>,
    val total: Int,
    val page: Int,
    val page_size: Int,
    val total_pages: Int
)