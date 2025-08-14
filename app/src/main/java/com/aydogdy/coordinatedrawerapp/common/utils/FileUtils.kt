package com.aydogdy.coordinatedrawerapp.common.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import java.io.File
import java.io.OutputStream

object FileSaveUtils {
    fun saveBitmapToPictures(ctx: Context, bmp: Bitmap, name: String): String? {
        val fos: OutputStream?
        val uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val cv = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, name)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Points")
            }
            ctx.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cv)
        } else {
            val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
            val f = File(dir, name)
            f.outputStream().use { it.write(ByteArray(0)) } // ensure exists
            Uri.fromFile(f)
        } ?: return null

        fos = ctx.contentResolver.openOutputStream(uri)
        val ok = fos.use { out -> bmp.compress(Bitmap.CompressFormat.PNG, 100, out!!) }
        return if (ok) uri.toString() else null
    }
}