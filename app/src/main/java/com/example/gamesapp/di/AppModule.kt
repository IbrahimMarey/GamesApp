package com.example.gamesapp.di

import com.example.gamesapp.common.utils.Constants
import com.example.gamesapp.data.remote.GamesApi
import com.example.gamesapp.data.repository.GamesRepositoryImpl
import com.example.gamesapp.domain.repository.GamesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import com.example.gamesapp.domain.usecase.GetGameDetailsUseCase
import com.example.gamesapp.domain.usecase.GetGamesUseCase
import dagger.Binds
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    /*** Binds ***/
    @Binds
    @Singleton
    abstract fun bindGamesRepository(
        repoImpl: GamesRepositoryImpl
    ): GamesRepository

    companion object {

        /*** Provides OkHttpClient ***/
        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

        /*** Provides Retrofit ***/
        @Provides
        @Singleton
        fun provideRetrofit(client: OkHttpClient): Retrofit {
            return Retrofit.Builder()
                .baseUrl(Constants.API_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        /*** Provides GamesApi ***/
        @Provides
        @Singleton
        fun provideGamesApi(retrofit: Retrofit): GamesApi {
            return retrofit.create(GamesApi::class.java)
        }

        /*** Provides UseCases ***/
        @Provides
        @Singleton
        fun provideGetGamesUseCase(repo: GamesRepository): GetGamesUseCase {
            return GetGamesUseCase(repo)
        }

        @Provides
        @Singleton
        fun provideGetGameDetailsUseCase(repo: GamesRepository): GetGameDetailsUseCase {
            return GetGameDetailsUseCase(repo)
        }

        /*** Provides Coroutine Dispatcher ***/
        @Provides
        fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO
    }
}