package com.memory.pam5_NavigasiAntarLayar.viewmodel

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val isFavorite: Boolean = false
)