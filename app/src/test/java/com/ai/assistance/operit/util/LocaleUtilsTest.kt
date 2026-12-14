package com.ai.assistance.operit.util

import org.junit.Assert.assertEquals
import org.junit.Test

class LocaleUtilsTest {
    @Test
    fun `indonesian is the default language`() {
        assertEquals(LocaleUtils.LanguageCodes.INDONESIAN, LocaleUtils.getDefaultLanguageCode())
    }
}
