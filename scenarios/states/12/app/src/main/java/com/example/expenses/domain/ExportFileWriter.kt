package com.example.expenses.domain

import java.io.File

data class ExportedFile(val file: File)

interface ExportFileWriter {
    /** Writes [content] as UTF-8 and returns the file. Throws [java.io.IOException] if it cannot. */
    suspend fun write(fileName: String, content: String): ExportedFile
}
