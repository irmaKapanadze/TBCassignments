package com.example.tbc_projects.domain.model

data class Category(
    val id: String,
    val name: String,
    val depth: Int,
    val children: List<Category>,
)
