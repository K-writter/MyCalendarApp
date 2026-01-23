package com.yourname.mycalendarapp.data.repository

import com.yourname.mycalendarapp.data.database.EventDao
import com.yourname.mycalendarapp.data.model.Event
import kotlinx.coroutines.flow.Flow
import org.threeten.bp.LocalDateTime

// 移除 @Inject 注解，使用普通构造函数
class EventRepository(private val eventDao: EventDao) {

    suspend fun insertEvent(event: Event): Long {
        return eventDao.insert(event)
    }

    suspend fun updateEvent(event: Event) {
        eventDao.update(event)
    }

    suspend fun deleteEvent(event: Event) {
        eventDao.delete(event)
    }

    fun getEventsBetween(start: LocalDateTime, end: LocalDateTime): Flow<List<Event>> {
        return eventDao.getEventsBetween(start, end)
    }

    fun getEventsByDate(date: LocalDateTime): Flow<List<Event>> {
        return eventDao.getEventsByDate(date)
    }

    suspend fun getEventById(id: Long): Event? {
        return eventDao.getEventById(id)
    }
}