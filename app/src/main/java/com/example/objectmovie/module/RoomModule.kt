package com.example.objectmovie.module

import android.app.Application
import androidx.room.Room
import com.example.objectmovie.reservation.room.ReservationDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {
    @Provides
    // 앱 실행 동안 하나의 DB 인스턴스만 사용
    @Singleton
    fun provideReservationDatabase(application: Application): ReservationDatabase {
        return Room.databaseBuilder(
            application,
            ReservationDatabase::class.java,
            "reservation_database"
        ).build()
    }

    // DB 객체에서 Dao를 꺼내서 Hilt에 등록
    @Provides
    @Singleton
    fun provideReservationDao(database: ReservationDatabase) = database.reservationDao()
}