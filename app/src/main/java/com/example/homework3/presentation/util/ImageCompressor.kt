package com.example.homework3.presentation.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore.Images.Media.getBitmap
import androidx.core.content.FileProvider
import com.example.homework3.BuildConfig
import com.example.homework3.R
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    fun compressToJpeg80AndSave(context: Context, inputUri: Uri): Uri {
        val bitmap = decodeBitmap(context, inputUri)
        val baos = ByteArrayOutputStream()
        val ok = bitmap.compress(Bitmap.CompressFormat.JPEG, 80, baos)
        if (!ok) error(context.getString(R.string.compress_error))

        val outFile = File(
            context.cacheDir, context.getString(
                R.string.compressed_file_name,
                System.currentTimeMillis()
            )
        )
        FileOutputStream(outFile).use { it.write(baos.toByteArray()) }
        return FileProvider.getUriForFile(
            context,
            context.getString(
                R.string.fileprovider_format,
                BuildConfig.APPLICATION_ID
            ),
            outFile
        )
    }

    private fun decodeBitmap(context: Context, uri: Uri): Bitmap {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(source)
        } else {
            @Suppress("DEPRECATION")
            getBitmap(context.contentResolver, uri)
        }
    }
}