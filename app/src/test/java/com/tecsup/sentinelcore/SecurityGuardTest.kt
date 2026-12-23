package com.tecsup.sentinelcore

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SecurityGuardTest {
    @Test
    fun isSafeInputRejectsBlankLongAndTraversalLikeInput() {
        assertFalse(SecurityGuard.isSafeInput(null))
        assertFalse(SecurityGuard.isSafeInput("  "))
        assertFalse(SecurityGuard.isSafeInput("a".repeat(201)))
        assertFalse(SecurityGuard.isSafeInput("folder/../file"))
    }

    @Test
    fun isSafeInputAcceptsNonBlankInputWithinLimitWithoutDoubleDots() {
        assertTrue(SecurityGuard.isSafeInput("user@example.com"))
        assertTrue(SecurityGuard.isSafeInput("a".repeat(200)))
    }
}
