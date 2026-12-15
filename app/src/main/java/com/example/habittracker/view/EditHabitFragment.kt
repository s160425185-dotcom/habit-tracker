package com.example.habittracker.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.habittracker.databinding.FragmentEditHabitBinding
import com.example.habittracker.model.HabitIcons
import com.example.habittracker.viewmodel.EditHabitViewModel

class EditHabitFragment : Fragment(), EditHabitListener {

    private var _binding: FragmentEditHabitBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: EditHabitViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[EditHabitViewModel::class.java]

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            HabitIcons.all.map { it.label }
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerIcon.adapter = spinnerAdapter

        val uuid = EditHabitFragmentArgs.fromBundle(requireArguments()).uuid
        if (viewModel.habitLD.value == null) {
            viewModel.fetch(uuid)
        }

        binding.listener = this
        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.habitLD.observe(viewLifecycleOwner) { habit ->
            binding.habit = habit
            val index = HabitIcons.all.indexOfFirst { it.key == habit.iconKey }
            if (index >= 0) binding.spinnerIcon.setSelection(index)
        }

        viewModel.savedLD.observe(viewLifecycleOwner) { saved ->
            if (saved) {
                Toast.makeText(requireContext(), "Habit updated", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
        }
    }

    override fun onSubmitClick(v: View) {
        val habit = binding.habit ?: return
        val name = habit.name.trim()
        val description = habit.description.trim()
        val unit = habit.unit.trim()
        val goal = binding.etGoal.text.toString().trim().toIntOrNull()

        binding.tilName.error = if (name.isEmpty()) "Habit name is required" else null
        binding.tilDescription.error = if (description.isEmpty()) "Description is required" else null
        binding.tilUnit.error = if (unit.isEmpty()) "Unit is required" else null
        binding.tilGoal.error =
            if (goal == null || goal <= 0) "Goal must be a number greater than 0" else null

        if (name.isEmpty() || description.isEmpty() || unit.isEmpty() || goal == null || goal <= 0) return

        val icon = HabitIcons.all[binding.spinnerIcon.selectedItemPosition]
        viewModel.update(name, description, goal, unit, icon.key, habit.uuid)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
