package com.example.objectmovie.module

import com.example.objectmovie.reservation.domain.repository.ReservationRepository
import com.example.objectmovie.reservation.room.repository.ImplementReservationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindReservationRepository(
        impl: ImplementReservationRepository
    ): ReservationRepository
}