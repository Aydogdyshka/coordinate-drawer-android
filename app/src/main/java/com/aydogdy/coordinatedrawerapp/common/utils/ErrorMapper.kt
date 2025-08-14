package com.aydogdy.coordinatedrawerapp.common.utils

import com.aydogdy.coordinatedrawerapp.R
import retrofit2.HttpException
import java.io.IOException

object ErrorMapper {
    fun map(t: Throwable, resourceProvider: ResourceProvider): String = when (t) {
        is HttpException -> resourceProvider.getString(R.string.server_error)
        is IOException -> resourceProvider.getString(R.string.network_error)
        else -> resourceProvider.getString(R.string.unknown_error)
    }
}