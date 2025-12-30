package com.example.tbc_projects.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String,
    @SerialName("name_de")
    val name_de: String,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("bgl_number")
    val bgl_number: Int? = null,
    @SerialName("bgl_variant")
    val bgl_variant: Int? = null,
    @SerialName("order_id")
    val order_id: Int? = null,
    @SerialName("main")
    val main: String? = null,
    @SerialName("children")
    val children: List<CategoryDto> = emptyList(),
)