package com.yourname.mycalendarapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.yourname.mycalendarapp.databinding.FragmentMonthBinding
import com.yourname.mycalendarapp.ui.adapter.MonthAdapter
import org.threeten.bp.LocalDate
import org.threeten.bp.YearMonth
import org.threeten.bp.format.DateTimeFormatter

class MonthFragment : Fragment() {

    private var _binding: FragmentMonthBinding? = null
    private val binding get() = _binding!!
    private lateinit var monthAdapter: MonthAdapter
    private var currentDate: LocalDate = LocalDate.now()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMonthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initMonthView()

        binding.btnPreviousMonth.setOnClickListener {
            currentDate = currentDate.minusMonths(1)
            updateMonthView()
        }

        binding.btnNextMonth.setOnClickListener {
            currentDate = currentDate.plusMonths(1)
            updateMonthView()
        }
    }

    private fun initMonthView() {
        updateMonthView()

        binding.monthRecyclerView.layoutManager = GridLayoutManager(requireContext(), 7)
        monthAdapter = MonthAdapter(emptyList()) { date ->
            // 点击日期处理
            showDateDetail(date)
        }
        binding.monthRecyclerView.adapter = monthAdapter
    }

    private fun updateMonthView() {
        val monthYear = currentDate.format(DateTimeFormatter.ofPattern("yyyy年 M月"))
        binding.tvMonthYear.text = monthYear

        val daysInMonth = getDaysInMonth()
        monthAdapter.updateData(daysInMonth)
    }

    private fun getDaysInMonth(): List<LocalDate> {
        val yearMonth = YearMonth.from(currentDate)
        val daysInMonth = yearMonth.lengthOfMonth()
        val firstDayOfMonth = currentDate.withDayOfMonth(1)
        val dayOfWeek = firstDayOfMonth.dayOfWeek.value % 7  // 转换为周日=0

        val days = mutableListOf<LocalDate>()

        // 添加上个月的日期
        // 方法1：使用简洁的写法
        for (i in 1..dayOfWeek) {
            days.add(firstDayOfMonth.minusDays((dayOfWeek - i + 1).toLong()))
        }

        // 添加当月的日期
        for (i in 1..daysInMonth) {
            days.add(currentDate.withDayOfMonth(i))
        }

        // 添加下个月的日期，凑够42天（6周）
        val remaining = 42 - days.size
        for (i in 1..remaining) {
            days.add(currentDate.plusMonths(1).withDayOfMonth(i))
        }

        return days
    }

    private fun showDateDetail(date: LocalDate) {
        // 暂时用 Toast 显示点击的日期
        android.widget.Toast.makeText(
            requireContext(),
            "点击了日期: ${date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))}",
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}