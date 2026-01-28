package com.karimali.usermanager.data.mappers

import com.karimali.usermanager.data.models.UserDto
import com.karimali.usermanager.domain.entities.UserEntity

fun UserEntity.toDto() = UserDto(
    name = name,
    age = age,
    jobTitle = jobTitle,
    gender = gender
)

fun UserDto.toEntity() = UserEntity(
    name = name,
    age = age,
    jobTitle = jobTitle,
    gender = gender
)
