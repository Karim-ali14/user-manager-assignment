package com.karimali.usermanager.domain.usecases

import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.data.mappers.toEntity
import com.karimali.usermanager.domain.entities.UserEntity
import com.karimali.usermanager.domain.repositories.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class FetchAllUsersUseCase @Inject constructor(private val userRepository: UserRepository) {
    operator fun invoke() : Flow<ResultState<List<UserEntity>>> = flow {
        emit(ResultState.Loading)
        try {

            userRepository.fetchAllUsers().collect { userDtos ->
                val entities = userDtos.map { it.toEntity() }
                if (entities.isEmpty()) {
                    emit(ResultState.EmptyData())
                } else {
                    emit(ResultState.Success(entities))
                }
            }

        }catch (e: Exception){
            emit(ResultState.Error(e.message.toString()))
        }
    }
}