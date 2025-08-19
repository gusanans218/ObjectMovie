package com.example.objectmovie.reservation.room.converter

import androidx.room.TypeConverter
import com.example.objectmovie.reservation.domain.customer.CustomerType

object CustomerTypeConverter {

    //  Room에는 enum 타입을 직접 저장할 수 없기 때문에 문자열로 변환해야 함
    // CustomerType.REGULAR → "REGULAR"
    @TypeConverter
    @JvmStatic
    fun fromType(type: CustomerType?): String? = type?.name

    //  DB에 저장된 문자열을 다시 enum 객체로 복원
    //  "REGULAR" → CustomerType.REGULAR
    @TypeConverter
    @JvmStatic
    fun toType(value: String?): CustomerType? = value?.let { CustomerType.valueOf(it) }
}