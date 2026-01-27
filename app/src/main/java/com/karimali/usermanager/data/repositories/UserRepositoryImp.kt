package com.karimali.usermanager.data.repositories

import com.karimali.usermanager.data.datasources.local.UserDao
import com.karimali.usermanager.data.models.UserDto
import com.karimali.usermanager.domain.repositories.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImp @Inject constructor(val userDao: UserDao) : UserRepository {

    override suspend fun insertUser(user: UserDto) = userDao.insertUser(userDto = user)

    override fun fetchAllUsers(): Flow<List<UserDto>> = userDao.fetchAllUsers()

}