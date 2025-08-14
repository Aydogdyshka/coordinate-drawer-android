package com.aydogdy.coordinatedrawerapp.common.utils

import android.content.Context
import androidx.annotation.StringRes
import javax.inject.Inject

interface ResourceProvider {
    fun getString(@StringRes resId: Int): String
}

class ResourceProviderImpl @Inject constructor(private val context: Context) : ResourceProvider {
    override fun getString(resId: Int): String = context.getString(resId)
}