package ttce.r600.composecatchup.domain.usecase

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import ttce.r600.composecatchup.di.IoDispatcher
import ttce.r600.composecatchup.domain.model.LoginRequest
import ttce.r600.composecatchup.domain.model.User
import ttce.r600.composecatchup.domain.repository.LoginRepository
import ttce.r600.composecatchup.utils.NetworkResult
import javax.inject.Inject

class PerformLoginUseCase @Inject constructor(
    private val repository: LoginRepository,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) {
    suspend operator fun invoke(loginRequest: LoginRequest): NetworkResult<User> = withContext(ioDispatcher) {
        val result = repository.login(loginRequest)
        if (result is NetworkResult.Success) {
            result.data?.token?.let {
                repository.saveUserToken(it)
            }
        }
        return@withContext result
    }
}
