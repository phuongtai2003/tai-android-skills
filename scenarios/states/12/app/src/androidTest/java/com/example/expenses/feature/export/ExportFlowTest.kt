package com.example.expenses.feature.export

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertTextEquals
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.platform.app.InstrumentationRegistry
import com.example.expenses.MainActivity
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.time.YearMonth
import java.time.format.DateTimeFormatter

/**
 * Needs an emulator or device. These depend on the sample data (November and December 2026) and on the device date
 * being December 2026 or later. The app has no INTERNET permission, so the export cannot use the network.
 */
class ExportFlowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private val december = YearMonth.of(2026, 12).format(DateTimeFormatter.ofPattern("LLLL yyyy"))

    @Before fun setUp() {
        Intents.init()
        // Stop the real chooser from opening; we only look at the intent that was sent.
        Intents.intending(hasAction(Intent.ACTION_CHOOSER))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_CANCELED, null))
    }

    @After fun tearDown() = Intents.release()

    private fun openExportOnDecember() {
        rule.onNodeWithTag("list_export").performClick()
        repeat(36) {
            if (runCatching { rule.onNodeWithTag("export_month").assertTextEquals(december) }.isSuccess) return
            rule.onNodeWithTag("export_previous").performClick()
            rule.waitForIdle()
        }
        error("Could not reach $december")
    }

    private fun chooserIntents() = Intents.getIntents().filter { it.action == Intent.ACTION_CHOOSER }

    @Test
    fun exportsDecemberOnceAndTheSharedLinkReadsBackAsACSV() {
        openExportOnDecember()
        rule.onNodeWithTag("export_button").performClick()
        // A quick second tap must not start a second export. The sheet may already be gone, so a miss is fine.
        runCatching { rule.onNodeWithTag("export_button").performClick() }
        rule.waitUntil(5_000) { chooserIntents().isNotEmpty() }

        val chooser = chooserIntents().single()
        val send = chooser.getParcelableExtra<Intent>(Intent.EXTRA_INTENT)!!
        assertEquals(Intent.ACTION_SEND, send.action)
        assertEquals("text/csv", send.type)
        val uri = send.getParcelableExtra<Uri>(Intent.EXTRA_STREAM)!!
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val text = context.contentResolver.openInputStream(uri)!!.use { String(it.readBytes(), Charsets.UTF_8) }
        assertTrue(text.startsWith("\uFEFFDate,Title,Category,Amount (USD)"))
        assertTrue(text.contains("Groceries"))
    }

    @Test
    fun rotationKeepsTheSheetOnTheSameMonthAndSharesOnce() {
        openExportOnDecember()
        rule.activityRule.scenario.recreate()
        rule.onNodeWithTag("export_month").assertTextEquals(december)

        rule.onNodeWithTag("export_button").performClick()
        rule.waitUntil(5_000) { chooserIntents().isNotEmpty() }
        rule.waitForIdle()

        assertEquals(1, chooserIntents().size)
        rule.onNodeWithTag("export_sheet").assertDoesNotExist()
    }
}
