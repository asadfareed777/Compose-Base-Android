package ttce.r600.composecatchup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import ttce.r600.composecatchup.domain.repository.LoginRepository
import ttce.r600.composecatchup.domain.usecase.PerformLoginUseCase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun providePerformLoginUseCase(
        repository: LoginRepository,
        @IoDispatcher ioDispatcher: CoroutineDispatcher
    ): PerformLoginUseCase {
        return PerformLoginUseCase(repository, ioDispatcher)
    }
}
