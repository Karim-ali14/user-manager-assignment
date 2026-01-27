package com.karimali.usermanager.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.karimali.usermanager.domain.entities.UserEntity

@Entity(tableName = "users")
data class UserDto(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: String
) {
    fun toEntity() = UserEntity(id, name, age, jobTitle, gender)
}