package ttce.r600.composecatchup.presentation.screens

import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import ttce.r600.composecatchup.base.BaseViewModel
import ttce.r600.composecatchup.base.UiState
import ttce.r600.composecatchup.di.IoDispatcher
import ttce.r600.composecatchup.domain.repository.LoginRepository
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val loginRepository: LoginRepository,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : BaseViewModel<Boolean>(ioDispatcher) {

    init {
        checkLoginStatus()
    }

    private fun checkLoginStatus() {
        viewModelScope.launch {
            delay(2000) // Splash delay
            val token = loginRepository.getUserToken().first()
            _uiState.value = UiState.Success(token != null)
        }
    }
}
