package com.example.artspace

data class MainState(
    val imageID: Int = 0,
    val title: String = "",
    val authorAndYear: String = "",
    val hasNext: Boolean = false,
    val hasPrevious: Boolean = false
)