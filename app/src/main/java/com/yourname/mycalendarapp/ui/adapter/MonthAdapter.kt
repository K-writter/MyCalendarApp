package com.yourname.mycalendarapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.yourname.mycalendarapp.R
import org.threeten.bp.LocalDate

class MonthAdapter(
    private var dates: List<LocalDate>,
    private val onDateClick: (LocalDate) -> Unit
) : RecyclerView.Adapter<MonthAdapter.ViewHolder>() {

    private val currentDate = LocalDate.now()
    private val selectedDate = LocalDate.now()

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dateText: TextView = itemView.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_month_day, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val date = dates[position]
        val isCurrentMonth = date.month == currentDate.month

        holder.dateText.text = date.dayOfMonth.toString()

        // 设置样式
        val context = holder.itemView.context
        if (!isCurrentMonth) {
            holder.dateText.setTextColor(
                ContextCompat.getColor(context, android.R.color.darker_gray)
            )
        } else if (date == currentDate) {
            holder.dateText.setTextColor(
                ContextCompat.getColor(context, R.color.colorPrimary)
            )
        } else {
            holder.dateText.setTextColor(
                ContextCompat.getColor(context, android.R.color.black)
            )
        }

        holder.itemView.setOnClickListener {
            onDateClick(date)
        }
    }

    override fun getItemCount(): Int = dates.size

    fun updateData(newDates: List<LocalDate>) {
        dates = newDates
        notifyDataSetChanged()
    }
}