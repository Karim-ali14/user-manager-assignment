package com.karimali.usermanager.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.data.models.UserDto
import com.karimali.usermanager.domain.usecases.AddUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class InputViewModel @Inject constructor(
    private val addUserUseCase: AddUserUseCase
): ViewModel() {

    private val _insertState =
        MutableStateFlow<ResultState<Unit>>(ResultState.Initial)
    val insertState: StateFlow<ResultState<Unit>> = _insertState

    fun addUser(userDto: UserDto){
        viewModelScope.launch {
            _insertState.value = ResultState.Loading
            try {
                addUserUseCase(
                    userDto = userDto
                )
                _insertState.value = ResultState.Success(Unit)
            }catch (e: Exception){
                _insertState.value = ResultState.Error(error = e.message.toString())
            }
        }
    }
}