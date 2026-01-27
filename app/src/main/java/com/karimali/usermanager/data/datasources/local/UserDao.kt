package com.karimali.usermanager.data.datasources.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.karimali.usermanager.data.models.UserDto
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao{

    @Insert
    suspend fun insertUser(userDto: UserDto)

    @Query("SELECT * FROM users")
    fun fetchAllUsers(): Flow<List<UserDto>>
}
