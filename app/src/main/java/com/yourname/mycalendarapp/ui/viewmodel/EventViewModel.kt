package com.yourname.mycalendarapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.yourname.mycalendarapp.data.database.CalendarDatabase
import com.yourname.mycalendarapp.data.model.Event
import com.yourname.mycalendarapp.data.repository.EventRepository
import kotlinx.coroutines.launch
import org.threeten.bp.LocalDateTime

// 改为继承 AndroidViewModel，可以访问 Application 上下文
class EventViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EventRepository
    private val _events = MutableLiveData<List<Event>>()
    val events: LiveData<List<Event>> = _events

    init {
        // 在 init 块中初始化 repository
        val eventDao = CalendarDatabase.getDatabase(application).eventDao()
        repository = EventRepository(eventDao)
    }

    fun addEvent(event: Event) {
        viewModelScope.launch {
            repository.insertEvent(event)
        }
    }

    fun updateEvent(event: Event) {
        viewModelScope.launch {
            repository.updateEvent(event)
        }
    }

    fun deleteEvent(event: Event) {
        viewModelScope.launch {
            repository.deleteEvent(event)
        }
    }

    fun loadEventsBetween(start: LocalDateTime, end: LocalDateTime) {
        viewModelScope.launch {
            repository.getEventsBetween(start, end).collect { eventList ->
                _events.value = eventList
            }
        }
    }
}