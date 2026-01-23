package com.yourname.mycalendarapp.ui.view

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.yourname.mycalendarapp.databinding.ActivityAddEditEventBinding
import com.yourname.mycalendarapp.data.model.Event
import com.yourname.mycalendarapp.ui.viewmodel.EventViewModel
import org.threeten.bp.LocalDateTime
import org.threeten.bp.format.DateTimeFormatter
import java.util.*

class AddEditEventActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditEventBinding
    private lateinit var viewModel: EventViewModel
    private var startDateTime = LocalDateTime.now()
    private var endDateTime = LocalDateTime.now().plusHours(1)
    private var eventId: Long = -1
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddEditEventBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(EventViewModel::class.java)

        initViews()
        loadEventData()
    }

    private fun initViews() {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = if (eventId != -1L) "编辑日程" else "添加日程"

        updateDateTimeDisplay()

        binding.tvStartDate.setOnClickListener { showDatePicker(true) }
        binding.tvStartTime.setOnClickListener { showTimePicker(true) }
        binding.tvEndDate.setOnClickListener { showDatePicker(false) }
        binding.tvEndTime.setOnClickListener { showTimePicker(false) }
        binding.btnSave.setOnClickListener { saveEvent() }

        if (eventId != -1L) {
            binding.btnDelete.visibility = View.VISIBLE
            binding.btnDelete.setOnClickListener { deleteEvent() }
        }
    }

    private fun loadEventData() {
        eventId = intent.getLongExtra("EVENT_ID", -1)
    }

    private fun updateDateTimeDisplay() {
        binding.tvStartDate.text = startDateTime.format(dateFormatter)
        binding.tvStartTime.text = startDateTime.format(timeFormatter)
        binding.tvEndDate.text = endDateTime.format(dateFormatter)
        binding.tvEndTime.text = endDateTime.format(timeFormatter)
    }

    private fun showDatePicker(isStartDate: Boolean) {
        val calendar = Calendar.getInstance()
        calendar.time = Date()

        val datePicker = DatePickerDialog(
            this,
            { _, year, month, day ->
                if (isStartDate) {
                    startDateTime = startDateTime.withYear(year)
                        .withMonth(month + 1)
                        .withDayOfMonth(day)
                } else {
                    endDateTime = endDateTime.withYear(year)
                        .withMonth(month + 1)
                        .withDayOfMonth(day)
                }
                updateDateTimeDisplay()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePicker.show()
    }

    private fun showTimePicker(isStartTime: Boolean) {
        val calendar = Calendar.getInstance()
        calendar.time = Date()

        val timePicker = TimePickerDialog(
            this,
            { _, hour, minute ->
                if (isStartTime) {
                    startDateTime = startDateTime.withHour(hour)
                        .withMinute(minute)
                } else {
                    endDateTime = endDateTime.withHour(hour)
                        .withMinute(minute)
                }
                updateDateTimeDisplay()
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        )
        timePicker.show()
    }

    private fun saveEvent() {
        val title = binding.etTitle.text.toString().trim()
        if (title.isEmpty()) {
            Toast.makeText(this, "请输入标题", Toast.LENGTH_SHORT).show()
            return
        }

        val description = binding.etDescription.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()

        val event = Event(
            title = title,
            description = description,
            startTime = startDateTime,
            endTime = endDateTime,
            location = location,
            reminderMinutes = if (binding.cbReminder.isChecked) 30 else 0,
            isAllDay = binding.cbAllDay.isChecked
        )
        viewModel.addEvent(event)


        // TODO: 保存到数据库
        Toast.makeText(this, "日程保存成功", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun deleteEvent() {
        // TODO: 删除事件
        Toast.makeText(this, "日程已删除", Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}