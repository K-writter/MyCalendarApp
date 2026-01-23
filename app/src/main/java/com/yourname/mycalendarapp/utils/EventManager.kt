package com.yourname.mycalendarapp.utils

import com.yourname.mycalendarapp.data.model.Event

object EventManager {

    // 使用空列表，而不是示例数据
    private val events = mutableListOf<Event>()

    // 获取所有事件
    fun getEvents(): List<Event> {
        return events
    }

    // 添加新事件
    fun addEvent(event: Event) {
        events.add(event)
    }

    // 根据ID删除事件
    fun removeEvent(id: Long): Boolean {
        val event = events.find { it.id == id }
        return event?.let {
            events.remove(it)
            true
        } ?: false
    }

    // 更新事件
    fun updateEvent(updatedEvent: Event): Boolean {
        val index = events.indexOfFirst { it.id == updatedEvent.id }
        return if (index != -1) {
            events[index] = updatedEvent
            true
        } else {
            false
        }
    }
}