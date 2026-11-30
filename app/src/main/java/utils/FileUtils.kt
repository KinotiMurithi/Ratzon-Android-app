package com.example.ratzon.utils

import android.content.ContentResolver
import android.net.Uri
import android.provider.OpenableColumns
import com.example.ratzon.data.SelectedFile
import java.util.Locale

fun readSelectedFile(
    contentResolver: ContentResolver,
    uri: Uri
): SelectedFile {

    var fileName = uri.lastPathSegment ?: "Unknown file"
    var fileSize: Long? = null

    contentResolver.query(
        uri,
        arrayOf(
            OpenableColumns.DISPLAY_NAME,
            OpenableColumns.SIZE
        ),
        null,
        null,
        null
    )?.use { cursor ->

        if (cursor.moveToFirst()) {

            val nameIndex = cursor.getColumnIndex(
                OpenableColumns.DISPLAY_NAME
            )

            val sizeIndex = cursor.getColumnIndex(
                OpenableColumns.SIZE
            )

            if (nameIndex >= 0) {
                fileName = cursor.getString(nameIndex) ?: fileName
            }

            if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) {
                fileSize = cursor.getLong(sizeIndex)
            }
        }
    }

    val mimeType = contentResolver.getType(uri)
        ?: "application/octet-stream"

    return SelectedFile(
        uri = uri,
        name = fileName,
        sizeBytes = fileSize,
        mimeType = mimeType
    )
}

fun formatFileSize(size: Long?): String {

    if (size == null || size < 0) {
        return "Size unavailable"
    }

    if (size < 1024) {
        return "$size B"
    }

    if (size < 1024 * 1024) {
        return String.format(
            Locale.getDefault(),
            "%.1f KB",
            size / 1024.0
        )
    }

    if (size < 1024L * 1024L * 1024L) {
        return String.format(
            Locale.getDefault(),
            "%.1f MB",
            size / (1024.0 * 1024.0)
        )
    }

    return String.format(
        Locale.getDefault(),
        "%.2f GB",
        size / (1024.0 * 1024.0 * 1024.0)
    )
}

fun getFileCategory(mimeType: String): String {

    return when {
        mimeType.startsWith("video/") -> "VIDEO"
        mimeType.startsWith("image/") -> "IMAGE"
        mimeType.startsWith("audio/") -> "AUDIO"
        mimeType.startsWith("application/pdf") -> "PDF"
        else -> "FILE"
    }
}