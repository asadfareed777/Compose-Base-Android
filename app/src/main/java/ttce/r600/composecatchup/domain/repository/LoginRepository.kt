package ttce.r600.composecatchup.domain.repository

import kotlinx.coroutines.flow.Flow
import ttce.r600.composecatchup.domain.model.User
import ttce.r600.composecatchup.domain.model.LoginRequest
import ttce.r600.composecatchup.utils.NetworkResult

interface LoginRepository {
    suspend fun login(loginRequest: LoginRequest): NetworkResult<User>
    suspend fun saveUserToken(token: String)
    fun getUserToken(): Flow<String?>
}
