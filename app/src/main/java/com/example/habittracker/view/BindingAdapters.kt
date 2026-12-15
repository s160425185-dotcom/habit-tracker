package com.example.habittracker.view

import android.content.res.ColorStateList
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.databinding.BindingAdapter
import com.example.habittracker.R
import com.example.habittracker.model.HabitIcons
import com.google.android.material.card.MaterialCardView
import com.google.android.material.progressindicator.LinearProgressIndicator

@BindingAdapter("habitIcon")
fun setHabitIcon(view: ImageView, iconKey: String?) {
    view.setImageResource(HabitIcons.resFor(iconKey ?: ""))
}

@BindingAdapter("goal", "progress", "completed")
fun setProgress(view: LinearProgressIndicator, goal: Int, progress: Int, completed: Boolean) {
    view.max = if (goal > 0) goal else 1
    view.setProgressCompat(progress, false)
    val colorRes = if (completed) R.color.green else R.color.primary
    view.setIndicatorColor(ContextCompat.getColor(view.context, colorRes))
}

@BindingAdapter("statusCompleted")
fun setStatusStyle(view: TextView, completed: Boolean) {
    val ctx = view.context
    if (completed) {
        view.setTextColor(ContextCompat.getColor(ctx, R.color.white))
        view.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(ctx, R.color.green))
    } else {
        view.setTextColor(0xFF424242.toInt())
        view.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(ctx, R.color.gray_chip))
    }
}

@BindingAdapter("cardCompleted")
fun setCardStyle(view: MaterialCardView, completed: Boolean) {
    if (completed) {
        view.strokeColor = ContextCompat.getColor(view.context, R.color.green)
        view.strokeWidth = (2 * view.resources.displayMetrics.density).toInt()
    } else {
        view.strokeWidth = 0
    }
}

@BindingAdapter("enabledAlpha")
fun setEnabledAlpha(view: View, enabled: Boolean) {
    view.isEnabled = enabled
    view.alpha = if (enabled) 1f else 0.4f
}

@BindingAdapter("visibleIf")
fun setVisibleIf(view: View, visible: Boolean) {
    view.visibility = if (visible) View.VISIBLE else View.GONE
}
