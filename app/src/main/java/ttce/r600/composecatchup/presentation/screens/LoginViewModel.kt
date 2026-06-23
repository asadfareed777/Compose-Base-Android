package ttce.r600.composecatchup.presentation.screens

import androidx.compose.runtime.mutableStateOf
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import ttce.r600.composecatchup.base.BaseViewModel
import ttce.r600.composecatchup.base.UiState
import ttce.r600.composecatchup.di.IoDispatcher
import ttce.r600.composecatchup.domain.model.LoginRequest
import ttce.r600.composecatchup.domain.model.User
import ttce.r600.composecatchup.domain.usecase.PerformLoginUseCase
import ttce.r600.composecatchup.utils.NetworkResult
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val performLoginUseCase: PerformLoginUseCase,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : BaseViewModel<User>(ioDispatcher) {

    val username = mutableStateOf("")
    val password = mutableStateOf("")

    fun login() {
        if (username.value.isBlank() || password.value.isBlank()) {
            _uiState.value = UiState.Error("Username and password cannot be empty")
            return
        }

        launchWithState {
            val result = performLoginUseCase(LoginRequest(username.value, password.value))
            when (result) {
                is NetworkResult.Success -> result.data!!
                is NetworkResult.Error -> throw Exception(result.message)
                is NetworkResult.Loading -> throw Exception("Loading")
            }
        }
    }
}
