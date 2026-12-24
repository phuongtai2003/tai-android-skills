package com.example.expenses.core

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.core.app.ShareCompat
import androidx.core.content.FileProvider
import com.example.expenses.R
import com.example.expenses.domain.ExportedFile

/** Opens the Android share sheet with the CSV attached. Needs no storage permission. */
fun shareExport(activity: Activity, file: ExportedFile) {
    val uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file.file)
    Log.d("ShareExport", "Sharing ${file.file.name}: ${file.file.readText()}")
    val builder = ShareCompat.IntentBuilder(activity)
        .setType("text/csv")
        .setStream(uri)
        .setChooserTitle(R.string.export_share_title)
    builder.intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    builder.startChooser()
}
