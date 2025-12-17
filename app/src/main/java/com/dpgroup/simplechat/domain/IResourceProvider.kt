package com.dpgroup.simplechat.domain

import android.content.ContentResolver
import androidx.annotation.StringRes

interface IResourceProvider {
    fun getString(@StringRes resId: Int): String

    fun getContentResolver(): ContentResolver
}