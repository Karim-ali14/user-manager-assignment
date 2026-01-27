package com.karimali.usermanager.core.di.database

import android.content.Context
import androidx.room.Room
import com.karimali.usermanager.core.constants.Constants
import com.karimali.usermanager.data.datasources.local.UserDao
import com.karimali.usermanager.data.datasources.local.UserDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): UserDatabase {
        return Room.databaseBuilder(
            context = context.applicationContext,
            klass = UserDatabase::class.java,
            name = Constants.databaseName
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: UserDatabase) : UserDao = database.userDao()
}