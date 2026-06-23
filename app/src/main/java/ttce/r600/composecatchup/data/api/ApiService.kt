package ttce.r600.composecatchup.data.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import ttce.r600.composecatchup.data.model.LoginResponseDto
import ttce.r600.composecatchup.domain.model.LoginRequest

interface ApiService {
    @GET("sample/path")
    suspend fun getSampleData(): Response<Unit> // Replace Unit with actual data model

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponseDto>
}
