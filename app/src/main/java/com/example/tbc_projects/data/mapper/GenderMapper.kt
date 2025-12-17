package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.domain.models.Gender

fun String.toGender(): Gender = Gender.valueOf(this.uppercase())