package com.yourname.mycalendarapp.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        try {
            val eventId = intent.getLongExtra("event_id", -1)
            val title = intent.getStringExtra("event_title") ?: "日程提醒"
            val eventDescription = intent.getStringExtra("event_description") ?: ""  // 重命名变量

            showNotification(context, eventId, title, eventDescription)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun showNotification(
        context: Context,
        eventId: Long,
        title: String,
        eventDescription: String  // 重命名参数，避免冲突
    ) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        if (notificationManager == null) {
            return
        }

        val channelId = "calendar_reminders"

        // 创建通知渠道（针对 Android 8.0+）
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "日程提醒",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "日历应用的日程提醒"
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 100, 200, 300)
            }
            notificationManager.createNotificationChannel(channel)
        }

        // 构建通知
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle(title)
            .setContentText(eventDescription)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        // 发送通知
        try {
            // 确保 eventId 在 Int 范围内
            val notificationId = if (eventId > Int.MAX_VALUE.toLong() || eventId < 0) {
                eventId.hashCode() and 0x7fffffff  // 确保为正数
            } else {
                eventId.toInt()
            }

            notificationManager.notify(notificationId, notification)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}