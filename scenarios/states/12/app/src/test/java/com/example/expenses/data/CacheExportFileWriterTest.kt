package com.example.expenses.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.IOException
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit

class CacheExportFileWriterTest {
    @get:Rule val folder = TemporaryFolder()

    private val now = Instant.parse("2026-12-21T10:00:00Z")
    private val clock = Clock.fixed(now, ZoneOffset.UTC)

    @Test
    fun `writes UTF-8 bytes with the BOM intact`() = runTest {
        val text = "\uFEFFCafé,Gạo"
        val result = CacheExportFileWriter(folder.root, clock).write("a.csv", text)

        val bytes = result.file.readBytes()
        assertEquals(listOf(0xEF, 0xBB, 0xBF), bytes.take(3).map { it.toInt() and 0xFF })
        assertEquals(text, String(bytes, Charsets.UTF_8))
    }

    @Test
    fun `writes under the exports folder and deletes only files older than 24 hours`() = runTest {
        val dir = File(folder.root, "exports").also { it.mkdirs() }
        val old = File(dir, "old.csv").apply { writeText("x") }
        val recent = File(dir, "recent.csv").apply { writeText("x") }
        old.setLastModified(now.toEpochMilli() - TimeUnit.HOURS.toMillis(25))
        recent.setLastModified(now.toEpochMilli() - TimeUnit.HOURS.toMillis(23))

        val result = CacheExportFileWriter(folder.root, clock).write("new.csv", "hi")

        assertEquals(dir, result.file.parentFile)
        assertFalse(old.exists())
        assertTrue(recent.exists())
        assertTrue(result.file.exists())
    }

    @Test
    fun `throws IOException and leaves no files when the exports path is a plain file`() = runTest {
        val blocker = File(folder.root, "exports").apply { writeText("not a folder") }

        try {
            CacheExportFileWriter(folder.root, clock).write("a.csv", "hi")
            fail("expected IOException")
        } catch (expected: IOException) {
            // expected
        }
        assertTrue(blocker.isFile)
        assertEquals(listOf("exports"), folder.root.list()!!.toList())
    }

    @Test
    fun `throws IOException and removes the temp file when the final name is a folder`() = runTest {
        val dir = File(folder.root, "exports").also { it.mkdirs() }
        // A non-empty folder with the target name makes the rename fail after the temp file was written.
        File(dir, "a.csv").also { it.mkdirs() }
        File(dir, "a.csv/keep").writeText("x")

        try {
            CacheExportFileWriter(folder.root, clock).write("a.csv", "hi")
            fail("expected IOException")
        } catch (expected: IOException) {
            // expected
        }
        assertEquals(listOf("a.csv"), dir.list()!!.toList())
    }
}
