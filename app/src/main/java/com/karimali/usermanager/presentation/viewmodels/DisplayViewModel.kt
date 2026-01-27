package com.karimali.usermanager.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.domain.entities.UserEntity
import com.karimali.usermanager.domain.usecases.FetchAllUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class DisplayViewModel @Inject constructor(
    private val fetchAllUsersUseCase: FetchAllUsersUseCase
) : ViewModel(){
    private val _usersState = MutableStateFlow<ResultState<List<UserEntity>>>(ResultState.Initial)
    val userState : StateFlow<ResultState<List<UserEntity>>> get() = _usersState

    fun fetchAllUsers(){
        fetchAllUsersUseCase().onEach { resultState ->
            _usersState.value = resultState
        }.launchIn(viewModelScope)
    }
}