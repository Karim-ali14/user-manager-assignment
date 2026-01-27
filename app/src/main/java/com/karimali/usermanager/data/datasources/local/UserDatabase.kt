package com.karimali.usermanager.data.datasources.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.karimali.usermanager.data.models.UserDto

@Database(
    entities = [UserDto::class],
    version = 1,
    exportSchema = false
)
abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}