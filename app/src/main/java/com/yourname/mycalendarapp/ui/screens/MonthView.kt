package com.yourname.mycalendarapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yourname.mycalendarapp.utils.CalendarUtils
import com.yourname.mycalendarapp.utils.EventManager
import java.util.*

@Composable
fun MonthView() {
    var currentDate by remember { mutableStateOf(CalendarUtils.getCurrentDate()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 月份导航
        MonthNavigation(
            currentDate = currentDate,
            onPreviousMonth = {
                currentDate.add(Calendar.MONTH, -1)
                currentDate = Calendar.getInstance().apply {
                    timeInMillis = currentDate.timeInMillis
                }
            },
            onNextMonth = {
                currentDate.add(Calendar.MONTH, 1)
                currentDate = Calendar.getInstance().apply {
                    timeInMillis = currentDate.timeInMillis
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 星期标题
        WeekDaysHeader()

        Spacer(modifier = Modifier.height(8.dp))

        // 日期网格
        DateGridView(currentDate = currentDate)
    }
}

@Composable
fun MonthNavigation(
    currentDate: Calendar,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onPreviousMonth) {
            Icon(Icons.Filled.ArrowBack, "上个月")
        }

        Text(
            text = CalendarUtils.formatDate(currentDate),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        IconButton(onClick = onNextMonth) {
            Icon(Icons.Filled.ArrowForward, "下个月")
        }
    }
}

@Composable
fun WeekDaysHeader() {
    val weekDays = listOf("日", "一", "二", "三", "四", "五", "六")

    Row(modifier = Modifier.fillMaxWidth()) {
        weekDays.forEach { day ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = day,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (day == "日") Color.Red
                    else if (day == "六") Color.Blue
                    else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun DateGridView(currentDate: Calendar) {
    val year = currentDate.get(Calendar.YEAR)
    val month = currentDate.get(Calendar.MONTH) + 1

    val daysInMonth = CalendarUtils.getDaysInMonth(year, month)
    val firstDayOfWeek = CalendarUtils.getFirstDayOfWeek(year, month)

    // 生成日期列表
    val days = mutableListOf<DayItem>()

    // 添加上个月的日期
    for (i in 0 until firstDayOfWeek) {
        days.add(DayItem(day = "", isCurrentMonth = false))
    }

    // 添加当月日期
    for (day in 1..daysInMonth) {
        days.add(DayItem(
            day = day.toString(),
            isCurrentMonth = true,
            hasEvents = EventManager.getEventsForDay(year, month, day).isNotEmpty(),
            isToday = CalendarUtils.isToday(year, month, day)
        ))
    }

    // 添加下个月的日期（补全42个格子）
    while (days.size < 42) {
        days.add(DayItem(day = "", isCurrentMonth = false))
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier.fillMaxSize()
    ) {
        items(days) { dayItem ->
            DateCell(dayItem = dayItem, onClick = {
                if (dayItem.isCurrentMonth && dayItem.day.isNotEmpty()) {
                    println("点击了: ${dayItem.day}日")
                    // 这里可以跳转到日视图
                }
            })
        }
    }
}

data class DayItem(
    val day: String,
    val isCurrentMonth: Boolean = true,
    val hasEvents: Boolean = false,
    val isToday: Boolean = false
)

@Composable
fun DateCell(dayItem: DayItem, onClick: () -> Unit) {
    val backgroundColor = when {
        dayItem.isToday -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        !dayItem.isCurrentMonth -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        else -> MaterialTheme.colorScheme.surface
    }

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .background(backgroundColor, MaterialTheme.shapes.small)
            .clickable(
                enabled = dayItem.isCurrentMonth && dayItem.day.isNotEmpty(),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = dayItem.day,
                fontSize = 14.sp,
                fontWeight = if (dayItem.isToday) FontWeight.Bold else FontWeight.Normal,
                color = if (dayItem.isCurrentMonth)
                    MaterialTheme.colorScheme.onSurface
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (dayItem.hasEvents) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.shapes.small
                        )
                )
            }
        }
    }
}