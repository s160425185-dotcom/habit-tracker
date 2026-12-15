package com.example.habittracker.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.example.habittracker.databinding.ItemHabitBinding
import com.example.habittracker.model.Habit

class HabitAdapter(
    private val habitList: ArrayList<Habit>,
    private val onProgressChange: (Habit, Int) -> Unit
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>(), HabitCardListener {

    class HabitViewHolder(var binding: ItemHabitBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun getItemCount(): Int = habitList.size

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        holder.binding.habit = habitList[position]
        holder.binding.listener = this
    }

    fun updateHabitList(newList: List<Habit>) {
        habitList.clear()
        habitList.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onPlusClick(v: View, habit: Habit) {
        onProgressChange(habit, 1)
    }

    override fun onMinusClick(v: View, habit: Habit) {
        onProgressChange(habit, -1)
    }

    override fun onTitleClick(v: View, habit: Habit) {
        val action = DashboardFragmentDirections.actionDashboardToEdit(habit.uuid)
        Navigation.findNavController(v).navigate(action)
    }
}
