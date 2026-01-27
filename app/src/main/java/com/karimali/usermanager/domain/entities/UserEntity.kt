package com.karimali.usermanager.domain.entities

data class UserEntity(
    val id: Long = 0,
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: String
)