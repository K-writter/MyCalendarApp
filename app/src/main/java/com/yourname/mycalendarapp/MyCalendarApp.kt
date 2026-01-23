package com.yourname.mycalendarapp

import android.app.Application
import com.jakewharton.threetenabp.AndroidThreeTen

class MyCalendarApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // 初始化ThreeTenABP库
        AndroidThreeTen.init(this)
    }
}