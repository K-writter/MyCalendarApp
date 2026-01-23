package com.yourname.mycalendarapp.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.yourname.mycalendarapp.ui.view.DayFragment
import com.yourname.mycalendarapp.ui.view.MonthFragment
import com.yourname.mycalendarapp.ui.view.WeekFragment

class CalendarPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> MonthFragment()
            1 -> WeekFragment()
            2 -> DayFragment()
            else -> MonthFragment()
        }
    }
}