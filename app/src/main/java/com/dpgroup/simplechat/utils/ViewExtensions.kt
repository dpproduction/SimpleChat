package com.dpgroup.simplechat.utils

import android.content.Context
import android.net.Uri
import android.os.SystemClock
import android.util.TypedValue
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.dpgroup.simplechat.R

fun View?.showKeyboard() {
    this?.touch()
}

fun View?.hideKeyboard(clearFocus: Boolean = false) {
    this?.run {
        try {
            val imm = this.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.takeIf { it.isActive }?.hideSoftInputFromWindow(this.windowToken, 0)
            if (clearFocus) {
                clearFocus()
            }
        } catch (_: Exception) {
        }
    }
}

fun View.touch(delay: Long = 300, callback: () -> Unit = {}) {
    postDelayed({
        dispatchTouchEvent(
            MotionEvent.obtain(
                SystemClock.uptimeMillis(),
                SystemClock.uptimeMillis(),
                MotionEvent.ACTION_DOWN,
                0f,
                0f,
                0
            )
        )
        dispatchTouchEvent(
            MotionEvent.obtain(
                SystemClock.uptimeMillis(),
                SystemClock.uptimeMillis(),
                MotionEvent.ACTION_UP,
                0f,
                0f,
                0
            )
        )
        callback.invoke()
    }, delay)
}

fun ImageView.showImage(uri: Uri? = null, url: String? = null, circleCrop: Boolean = true) {
    val request = Glide.with(this)
        .load(uri ?: url)
        .placeholder(R.drawable.avatar_placeholder)
        .transition(DrawableTransitionOptions.withCrossFade(300))
    val finalRequest = if (circleCrop) {
        request.circleCrop()
    } else {
        request
    }
    finalRequest.into(this)
}