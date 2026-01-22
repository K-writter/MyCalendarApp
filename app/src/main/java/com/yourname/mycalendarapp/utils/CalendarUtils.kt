package com.yourname.mycalendarapp.utils

import java.util.Calendar

object CalendarUtils {
    fun getCurrentDate(): Calendar {
        return Calendar.getInstance()
    }

    fun getDaysInMonth(year: Int, month: Int): Int {
        val calendar = Calendar.getInstance()
        calendar.set(year, month - 1, 1)
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    }

    fun getFirstDayOfWeek(year: Int, month: Int): Int {
        val calendar = Calendar.getInstance()
        calendar.set(year, month - 1, 1)
        return calendar.get(Calendar.DAY_OF_WEEK) - 1 // 0=周日, 1=周一...
    }

    fun isToday(year: Int, month: Int, day: Int): Boolean {
        val today = Calendar.getInstance()
        return today.get(Calendar.YEAR) == year &&
                today.get(Calendar.MONTH) + 1 == month &&
                today.get(Calendar.DAY_OF_MONTH) == day
    }

    fun formatDate(calendar: Calendar): String {
        return "${calendar.get(Calendar.YEAR)}年${calendar.get(Calendar.MONTH) + 1}月"
    }
}