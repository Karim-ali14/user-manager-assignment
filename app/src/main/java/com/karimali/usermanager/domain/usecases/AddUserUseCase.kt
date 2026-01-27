package com.karimali.usermanager.domain.usecases

import com.karimali.usermanager.data.models.UserDto
import com.karimali.usermanager.domain.repositories.UserRepository

class AddUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(userDto: UserDto){
        userRepository.insertUser(
            user = userDto
        )
    }
}