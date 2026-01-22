package com.yourname.mycalendarapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Event
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yourname.mycalendarapp.ui.theme.MyCalendarAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCalendarAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalendarApp()
                }
            }
        }
    }
}

@Composable
fun CalendarApp() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "我的日历",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* 添加事件 */ },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, "添加事件")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // 标签栏
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("月视图") },
                    icon = { Icon(Icons.Filled.DateRange, contentDescription = null) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("周视图") },
                    icon = { Icon(Icons.Filled.Event, contentDescription = null) }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("日视图") }
                )
            }

            // 内容区域
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                when (selectedTab) {
                    0 -> MonthView()
                    1 -> WeekView()
                    2 -> DayView()
                }
            }
        }
    }
}

@Composable
fun MonthView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 月份导航
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { /* 上个月 */ }) {
                Text("‹ 上个月")
            }

            Text(
                text = "2026年1月",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            TextButton(onClick = { /* 下个月 */ }) {
                Text("下个月 ›")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 星期标题
        WeekDaysHeader()

        Spacer(modifier = Modifier.height(8.dp))

        // 日期网格
        DateGrid()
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
                    color = if (day == "日" || day == "六") Color.Red else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun DateGrid() {
    // 模拟1月份的日期
    val days = (1..31).map { it.toString() }

    Column {
        for (week in 0..5) { // 6周
            Row(modifier = Modifier.fillMaxWidth()) {
                for (dayInWeek in 0..6) { // 每周7天
                    val index = week * 7 + dayInWeek
                    if (index < days.size) {
                        DateCell(day = days[index], isToday = days[index] == "22")
                    } else {
                        // 空单元格
                        Box(modifier = Modifier.weight(1f).aspectRatio(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun DateCell(day: String, isToday: Boolean = false) {
    Box(
        modifier = Modifier
            .weight(1f)
            .aspectRatio(1f)
            .padding(2.dp)
            .background(
                color = if (isToday) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                else MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.small
            )
            .clickable { println("点击了：$day") },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = day,
                fontSize = 14.sp,
                fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                color = if (isToday) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurface
            )

            // 这里可以显示事件标记
            if (day == "15") {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color.Blue, shape = MaterialTheme.shapes.small)
                )
            }
        }
    }
}

@Composable
fun WeekView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("周视图 - 开发中...")
    }
}

@Composable
fun DayView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("日视图 - 开发中...")
    }
}