package com.example.expenses.core

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Colors = lightColorScheme(primary = Color(0xFF1B5E20), secondary = Color(0xFF558B2F))

@Composable
fun ExpensesTheme(content: @Composable () -> Unit) = MaterialTheme(colorScheme = Colors, content = content)
