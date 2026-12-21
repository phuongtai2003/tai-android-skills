package com.example.expenses.core

import com.example.expenses.data.CacheExportFileWriter
import com.example.expenses.data.InMemoryExpenseRepository
import com.example.expenses.domain.ExpenseRepository
import com.example.expenses.domain.ExportFileWriter
import java.io.File
import java.time.Clock

class AppContainer(cacheDir: File) {
    val clock: Clock = Clock.systemDefaultZone()
    val expenseRepository: ExpenseRepository = InMemoryExpenseRepository()
    val exportFileWriter: ExportFileWriter = CacheExportFileWriter(cacheDir, clock)
}
