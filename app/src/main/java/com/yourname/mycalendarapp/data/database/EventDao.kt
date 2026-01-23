package com.yourname.mycalendarapp.data.database

import androidx.room.*
import com.yourname.mycalendarapp.data.model.Event
import kotlinx.coroutines.flow.Flow
import org.threeten.bp.LocalDateTime

@Dao
interface EventDao {
    @Insert
    suspend fun insert(event: Event): Long

    @Update
    suspend fun update(event: Event)

    @Delete
    suspend fun delete(event: Event)

    @Query("SELECT * FROM events WHERE id = :id")
    suspend fun getEventById(id: Long): Event?

    @Query("SELECT * FROM events WHERE startTime BETWEEN :start AND :end ORDER BY startTime ASC")
    fun getEventsBetween(start: LocalDateTime, end: LocalDateTime): Flow<List<Event>>

    @Query("SELECT * FROM events WHERE DATE(startTime / 1000, 'unixepoch') = DATE(:date / 1000, 'unixepoch')")
    fun getEventsByDate(date: LocalDateTime): Flow<List<Event>>

    @Query("DELETE FROM events WHERE id = :id")
    suspend fun deleteById(id: Long)
}