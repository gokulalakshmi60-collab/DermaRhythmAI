package com.example.dermarhythmai.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

/**
 * Helper for safely saving camera/gallery images inside internal app storage (filesDir)
 * without requiring FileProvider XML or external storage permissions.
 */
object LocalImageStorage {
    private fun imagesDir(context: Context): File {
        val dir = File(context.filesDir, "skin_photos")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun saveBitmap(context: Context, bitmap: Bitmap, prefix: String = "check"): String? {
        return runCatching {
            val file = File(imagesDir(context), "${prefix}_${System.currentTimeMillis()}.jpg")
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 88, out)
            }
            file.absolutePath
        }.getOrNull()
    }

    fun copyUriToInternal(context: Context, uri: Uri, prefix: String = "photo"): String? {
        return runCatching {
            val file = File(imagesDir(context), "${prefix}_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            } ?: return null
            file.absolutePath
        }.getOrNull()
    }

    fun loadBitmap(path: String?): Bitmap? {
        if (path.isNullOrBlank()) return null
        return runCatching {
            val file = File(path)
            if (file.exists()) BitmapFactory.decodeFile(file.absolutePath) else null
        }.getOrNull()
    }
}
