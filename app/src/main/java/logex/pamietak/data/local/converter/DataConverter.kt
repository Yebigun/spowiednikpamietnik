package logex.pamietak.data.local.converter

import androidx.room.TypeConverter
import java.time.LocalDate

class DataConverter {

    @TypeConverter
    fun fromLocalDate(date: LocalDate): Long{
        return date.toEpochDay()
    }

    @TypeConverter
    fun toLocalDate(day: Long): LocalDate {
        return LocalDate.ofEpochDay(day)
    }
}