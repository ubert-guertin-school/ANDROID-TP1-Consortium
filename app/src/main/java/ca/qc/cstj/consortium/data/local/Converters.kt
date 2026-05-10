package ca.qc.cstj.consortium.data.local

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime

class Converters {

    @TypeConverter
    fun toLocalDateTime(dateTime: String) : LocalDateTime {
        return LocalDateTime.parse(dateTime)
    }
    @TypeConverter
    fun fromLocal(dateTime: LocalDateTime) : String {
        return dateTime.toString()
    }
}