package ttce.r600.composecatchup.data.remote

import ttce.r600.composecatchup.data.api.ApiService
import ttce.r600.composecatchup.data.model.LoginResponseDto
import ttce.r600.composecatchup.domain.model.LoginRequest
import retrofit2.Response
import javax.inject.Inject

class LoginRemoteDataSource @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun login(loginRequest: LoginRequest): Response<LoginResponseDto> {
        return apiService.login(loginRequest)
    }
}
