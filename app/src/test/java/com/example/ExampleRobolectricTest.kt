package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.aboutPillarsFor
import com.example.data.coursesFor
import com.example.data.historyErasFor
import com.example.data.newsPostsFor
import com.example.data.orgMembersFor
import com.example.data.stringsFor
import com.example.data.umcTimelineFor
import com.example.model.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Maritime Team`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Maritime Team", appName)
    }

    @Test
    fun `courses and org chart contain all expected entries`() {
        AppLanguage.entries.forEach { lang ->
            val strings = stringsFor(lang)
            assertEquals(5, coursesFor(lang).size)
            assertEquals(10, orgMembersFor(lang).size)
            assertEquals(3, aboutPillarsFor(lang).size)
            assertEquals(6, historyErasFor(lang).size)
            assertEquals(8, umcTimelineFor(lang).size)
            assertTrue(newsPostsFor(lang, strings).size >= 6)
            assertTrue(strings.heroMotto.isNotBlank())
        }
    }
}
