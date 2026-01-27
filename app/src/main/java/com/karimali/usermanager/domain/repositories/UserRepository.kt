package com.karimali.usermanager.domain.repositories

import com.karimali.usermanager.data.models.UserDto
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: UserDto)
    fun fetchAllUsers(): Flow<List<UserDto>>
}