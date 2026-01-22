package com.yourname.mycalendarapp.data.models

import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.*

data class Event(
    val id: Long = System.currentTimeMillis(),
    var title: String = "",
    var description: String = "",
    var startTime: Long = System.currentTimeMillis(),
    var endTime: Long = System.currentTimeMillis() + 3600000, // 1小时后
    var location: String = "",
    var reminderTime: Long = 0, // 提前提醒的时间（毫秒）
    var color: Int = 0xFF2196F3.toInt(),
    var isAllDay: Boolean = false
) {
    fun getFormattedDate(): String {
        val date = Date(startTime)
        val sdf = SimpleDateFormat("MM月dd日 HH:mm", Locale.CHINA)
        return sdf.format(date)
    }

    fun getDate(): Calendar {
        return Calendar.getInstance().apply {
            timeInMillis = startTime
        }
    }

    companion object {
        fun createSampleEvents(): List<Event> {
            return listOf(
                Event(
                    title = "团队会议",
                    description = "每周团队例会",
                    startTime = getTime(2026, 1, 15, 10, 0),
                    endTime = getTime(2026, 1, 15, 11, 0),
                    color = 0xFF2196F3.toInt()   // 正确的
                ),
                Event(
                    title = "医生预约",
                    description = "年度体检",
                    startTime = getTime(2026, 1, 20, 14, 30),
                    endTime = getTime(2026, 1, 20, 16, 0),
                    color = 0xFF4CAF50.toInt()
                ),
                Event(
                    title = "生日派对",
                    description = "朋友的生日聚会",
                    startTime = getTime(2026, 1, 22, 18, 0),
                    endTime = getTime(2026, 1, 22, 22, 0),
                    color = 0xFF9C27B0.toInt()
                )
            )
        }

        fun getTime(year: Int, month: Int, day: Int, hour: Int, minute: Int): Long {
            val calendar = Calendar.getInstance()
            calendar.set(year, month - 1, day, hour, minute)
            return calendar.timeInMillis
        }
    }
}