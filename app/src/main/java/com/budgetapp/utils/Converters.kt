// Type converters for Room database

package com.budgetapp.utils

import androidx.room.TypeConverter
import java.time.LocalDate

object Converters {
    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let { LocalDate.parse(it) }
    }

    @TypeConverter
    fun fromMap(map: Map<Int, Double>?): String? {
        return map?.entries?.joinToString(",") { "${it.key}:${it.value}" }
    }

    @TypeConverter
    fun toMap(value: String?): Map<Int, Double>? {
        if (value == null) return null
        return value.split(",").associate { 
            val (key, v) = it.split(":")
            key.toInt() to v.toDouble()
        }
    }
}
