package com.dpgroup.simplechat.presentation.base

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

interface FlowSubscriber {

    val flowLifecycleOwner: LifecycleOwner

    fun <T> Flow<T>.launchAndCollectInResumed(collector: suspend (T) -> Unit): Job {
        return launchAndCollectIn(Lifecycle.State.RESUMED, collector)
    }

    fun <T> Flow<T>.launchAndCollectInStarted(collector: suspend (T) -> Unit): Job {
        return launchAndCollectIn(Lifecycle.State.STARTED, collector)
    }

    fun <T> Flow<T>.launchAndCollectInCreated(collector: suspend (T) -> Unit): Job {
        return launchAndCollectIn(Lifecycle.State.CREATED, collector)
    }

    fun <T> Flow<T>.launchAndCollectIn(state: Lifecycle.State, collector: suspend (T) -> Unit): Job {
        return flowLifecycleOwner.lifecycleScope.launch {
            flowLifecycleOwner.repeatOnLifecycle(state) {
                collectLatest { collector(it) }
            }
        }
    }

    fun <T : Any, R : T?> Flow<R>.subscribe(collector: (T) -> Unit) {
        launchAndCollectInStarted {
            if (it != null) collector(it)
        }
    }
}