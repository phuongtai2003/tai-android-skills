package com.example.expenses.data

import com.example.expenses.domain.ExportFileWriter
import com.example.expenses.domain.ExportedFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.time.Clock
import java.util.concurrent.TimeUnit

/** Writes exports into `cacheDir/exports/`, which the system may clear and other apps cannot browse. */
class CacheExportFileWriter(
    private val cacheDir: File,
    private val clock: Clock,
) : ExportFileWriter {

    override suspend fun write(fileName: String, content: String): ExportedFile = withContext(Dispatchers.IO) {
        val dir = File(cacheDir, EXPORT_DIR)
        if (!dir.isDirectory && !dir.mkdirs()) throw IOException("Cannot create ${dir.name} folder")
        deleteOldFiles(dir)

        val target = File(dir, fileName)
        val temp = File(dir, "$fileName.tmp")
        try {
            temp.writeBytes(content.toByteArray(Charsets.UTF_8))
            // Rename last, so nobody ever sees a half-written file under the final name.
            if (!temp.renameTo(target)) {
                target.delete()
                if (!temp.renameTo(target)) throw IOException("Cannot move export into place")
            }
        } finally {
            // After a successful rename this does nothing; after a failure or cancel it removes the leftover.
            temp.delete()
        }
        ExportedFile(target)
    }

    private fun deleteOldFiles(dir: File) {
        val cutoff = clock.millis() - TimeUnit.HOURS.toMillis(MAX_AGE_HOURS)
        dir.listFiles()?.forEach { if (it.isFile && it.lastModified() < cutoff) it.delete() }
    }

    companion object {
        const val EXPORT_DIR = "exports"
        private const val MAX_AGE_HOURS = 24L
    }
}
