package com.dpgroup.simplechat.utils

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.withResumed
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

fun LifecycleOwner.launchWhenResumed(timeout: Long = 0, action: () -> Unit) = lifecycleScope.launch {
    if (timeout > 0) {
        delay(timeout)
    }
    withResumed {
        action.invoke()
    }
}