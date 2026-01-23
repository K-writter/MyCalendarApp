package com.yourname.mycalendarapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.yourname.mycalendarapp.data.database.Converters
import org.threeten.bp.LocalDateTime

@Entity(tableName = "events")
@TypeConverters(Converters::class)
data class Event(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val location: String = "",
    val color: Int = 0xFF2196F3.toInt(),
    val reminderMinutes: Int = 0,
    val isAllDay: Boolean = false,
    val recurrenceRule: String? = null
)