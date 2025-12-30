package com.example.tbc_projects.data.remote.mapper

import com.example.tbc_projects.data.remote.model.CategoryDto
import com.example.tbc_projects.domain.model.Category

fun CategoryDto.toDomain(depth: Int = 0): Category {
    return Category(
        id = id,
        name = name,
        depth = depth,
        children = children.map { it.toDomain(depth + 1) }
    )
}
