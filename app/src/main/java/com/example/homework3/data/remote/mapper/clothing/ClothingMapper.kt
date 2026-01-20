package com.example.homework3.data.remote.mapper.clothing

import com.example.homework3.data.remote.model.clothing.ClothingDto
import com.example.homework3.domain.model.clothing.Clothing

fun ClothingDto.toDomain(): Clothing {
    return Clothing(
        id=this.id,
        name=this.name,
        price=this.price,
        image=this.image,
        category=this.category
    )
}