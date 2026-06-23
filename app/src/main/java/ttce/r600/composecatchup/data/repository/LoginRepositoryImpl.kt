package ttce.r600.composecatchup.data.repository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ttce.r600.composecatchup.data.local.PreferenceManager
import ttce.r600.composecatchup.data.remote.LoginRemoteDataSource
import ttce.r600.composecatchup.di.IoDispatcher
import ttce.r600.composecatchup.domain.model.LoginRequest
import ttce.r600.composecatchup.domain.model.User
import ttce.r600.composecatchup.domain.repository.LoginRepository
import ttce.r600.composecatchup.utils.NetworkResult
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val remoteDataSource: LoginRemoteDataSource,
    private val preferenceManager: PreferenceManager,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : LoginRepository {

    override suspend fun login(loginRequest: LoginRequest): NetworkResult<User> = withContext(ioDispatcher) {
        return@withContext try {
            val response = remoteDataSource.login(loginRequest)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    val user = User(
                        id = body.id,
                        username = body.username,
                        email = body.email,
                        token = body.token
                    )
                    NetworkResult.Success(user)
                } else {
                    NetworkResult.Error("Empty response body")
                }
            } else {
                NetworkResult.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "An unknown error occurred")
        }
    }

    override suspend fun saveUserToken(token: String) = withContext(ioDispatcher) {
        preferenceManager.saveUserToken(token)
    }

    override fun getUserToken(): Flow<String?> {
        return preferenceManager.userToken
    }
}
