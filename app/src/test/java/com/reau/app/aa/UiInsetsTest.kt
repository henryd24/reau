package com.reau.app.aa

import com.reau.app.settings.REauSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UiInsetsTest {
    @Test
    fun `the request keeps the controls the same distance from every edge, in both kinds of insets`() {
        val ui = uiInsetsRequest(60).uiConfig
        for (insets in listOf(ui.contentInsets, ui.stableContentInsets)) {
            assertEquals(listOf(60, 60, 60, 60), listOf(insets.left, insets.top, insets.right, insets.bottom))
        }
        assertFalse("the margins are the video config's business", ui.hasMargins())
    }

    @Test
    fun `the distance reaches the session config and is off by default`() {
        assertEquals(0, REauSettings().aaConfig.uiInset)
        assertEquals(80, REauSettings(uiInset = 80).aaConfig.uiInset)
        assertTrue(REauSettings.MAX_UI_INSET in 1..AaVideo.HEIGHT / 2)
    }
}
