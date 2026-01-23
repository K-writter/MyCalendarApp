package com.yourname.mycalendarapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.yourname.mycalendarapp.databinding.ActivityMainBinding
import com.yourname.mycalendarapp.ui.adapter.CalendarPagerAdapter
import com.yourname.mycalendarapp.ui.view.AddEditEventActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val tabTitles = arrayOf("月视图", "周视图", "日视图")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()
        setupFab()
    }

    private fun setupViewPager() {
        // 简化的正确调用方式
        val adapter = CalendarPagerAdapter(this)
        binding.viewPager.adapter = adapter

        // 连接 TabLayout 和 ViewPager2
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }

    private fun setupFab() {
        binding.fabAddEvent.setOnClickListener {
            // 简化的正确调用方式
            val intent = Intent(this, AddEditEventActivity::class.java)
            startActivity(intent)
        }
    }
}