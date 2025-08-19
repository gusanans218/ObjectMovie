package com.example.objectmovie.module

import com.example.objectmovie.reservation.domain.usecase.UseCaseReservation
import com.example.objectmovie.reservation.domain.usecase.ImplmentUseCaseReservation
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {

    @Binds
    @Singleton
    abstract fun bindReservationUseCase(
        impl: ImplmentUseCaseReservation
    ): UseCaseReservation
}