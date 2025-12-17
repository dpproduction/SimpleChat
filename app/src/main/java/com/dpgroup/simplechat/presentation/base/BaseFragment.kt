package com.dpgroup.simplechat.presentation.base

import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.lifecycle.LifecycleOwner
import com.dpgroup.simplechat.presentation.base.FlowSubscriber
import com.google.android.material.snackbar.Snackbar

abstract class BaseFragment(@LayoutRes layoutResId: Int) : Fragment(layoutResId), FlowSubscriber {
    override val flowLifecycleOwner: LifecycleOwner
        get() = viewLifecycleOwner

    fun showSnackBar(text: String){
        Snackbar.make(
            requireView(),
            text,
            Snackbar.LENGTH_SHORT
        ).show()
    }
}