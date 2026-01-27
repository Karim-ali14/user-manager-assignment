package com.karimali.usermanager.domain.usecases

import com.karimali.usermanager.data.models.UserDto
import com.karimali.usermanager.domain.repositories.UserRepository
import javax.inject.Inject

class AddUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(userDto: UserDto){
        userRepository.insertUser(
            user = userDto
        )
    }
}