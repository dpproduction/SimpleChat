package com.dpgroup.simplechat.utils

import android.app.DatePickerDialog
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import com.dpgroup.simplechat.R
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

fun Fragment.enableDoubleBackToExit(
    timeout: Long = 2000L,
    message: String = getString(R.string.exit_confirmation),
) {
    var lastBackPressed = 0L

    requireActivity().onBackPressedDispatcher.addCallback(
        viewLifecycleOwner,
        object : OnBackPressedCallback(true) {

            override fun handleOnBackPressed() {
                val now = System.currentTimeMillis()

                if (now - lastBackPressed < timeout) {
                    requireActivity().finish()
                } else {
                    lastBackPressed = now
                    Snackbar.make(
                        requireView(),
                        message,
                        Snackbar.LENGTH_SHORT
                    ).show()
                }
            }
        }
    )
}

fun Fragment.showDatePicker(onDateSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePickerDialog = DatePickerDialog(
        requireContext(),
        { _, selectedYear, selectedMonth, selectedDay ->
            // selectedMonth от 0 до 11, поэтому прибавляем 1
            val selectedCalendar = Calendar.getInstance()
            selectedCalendar.set(selectedYear, selectedMonth, selectedDay)
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateString = format.format(selectedCalendar.time)
            onDateSelected(dateString)
        },
        year,
        month,
        day
    )

    datePickerDialog.show()
}