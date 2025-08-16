package com.hugerot.mystock.data.database

import androidx.room.TypeConverter
import java.util.Date

/**
 * Convertisseur pour que Room puisse stocker le type Date,
 * qui n'est pas supporté nativement. Il le transforme en Long (timestamp).
 */
class DateConverter {
    @TypeConverter
    fun toDate(timestamp: Long?): Date? {
        return timestamp?.let { Date(it) }
    }

    @TypeConverter
    fun toTimestamp(date: Date?): Long? {
        return date?.time
    }
}