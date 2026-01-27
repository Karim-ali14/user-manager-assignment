package com.karimali.usermanager.core.di.database

import com.karimali.usermanager.data.datasources.local.UserDao
import com.karimali.usermanager.data.repositories.UserRepositoryImp
import com.karimali.usermanager.domain.repositories.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepoProviders {

    @Singleton
    @Provides
    fun provideUserRepository(dao: UserDao) : UserRepository = UserRepositoryImp(userDao = dao)
}