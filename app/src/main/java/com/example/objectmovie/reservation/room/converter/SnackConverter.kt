package com.example.objectmovie.reservation.room.converter

import androidx.room.TypeConverter
import com.example.objectmovie.reservation.domain.snack.Snack


object SnackConverter {

    // [COKE, POPCORN] → "COKE,POPCORN"
    @TypeConverter
    @JvmStatic
    fun fromSnackList(snacks: List<Snack>?): String {
        return snacks?.joinToString(",") { it.name } ?: ""
    }

    // "COKE,POPCORN" → [COKE, POPCORN]
    @TypeConverter
    @JvmStatic
    fun toSnackList(data: String?): List<Snack> {
        return data
            ?.split(",")
            ?.mapNotNull { runCatching { Snack.valueOf(it) }.getOrNull() }
            ?: emptyList()
    }
}
