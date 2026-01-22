package com.yourname.mycalendarapp.utils

import com.yourname.mycalendarapp.data.models.Event
import java.util.Calendar

object EventManager {
    private val events = mutableListOf<Event>()

    init {
        // 添加示例事件
        events.addAll(Event.createSampleEvents())
    }

    fun getAllEvents(): List<Event> {
        return events.sortedBy { it.startTime }
    }

    fun getEventsForDay(year: Int, month: Int, day: Int): List<Event> {
        val calendar = Calendar.getInstance()
        return events.filter { event ->
            calendar.timeInMillis = event.startTime
            calendar.get(Calendar.YEAR) == year &&
                    calendar.get(Calendar.MONTH) + 1 == month &&
                    calendar.get(Calendar.DAY_OF_MONTH) == day
        }
    }

    fun addEvent(event: Event) {
        events.add(event)
        // 这里可以添加提醒设置
    }

    fun updateEvent(event: Event) {
        val index = events.indexOfFirst { it.id == event.id }
        if (index != -1) {
            events[index] = event
        }
    }

    fun deleteEvent(eventId: Long) {
        events.removeIf { it.id == eventId }
    }
}