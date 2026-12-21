package com.example.expenses

import android.app.Application
import com.example.expenses.core.AppContainer

class ExpensesApp : Application() {
    val container by lazy { AppContainer(cacheDir) }
}
