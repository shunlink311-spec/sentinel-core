package com.tecsup.sentinelcore

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SecurityGuardTest {
    @Test
    fun `rechaza nulos vacios y solo espacios`() {
        assertFalse(SecurityGuard.isSafeInput(null))
        assertFalse(SecurityGuard.isSafeInput(""))
        assertFalse(SecurityGuard.isSafeInput("   \t\n"))
    }

    @Test
    fun `respeta el limite exacto de 200 caracteres`() {
        assertTrue(SecurityGuard.isSafeInput("a".repeat(199)))
        assertTrue(SecurityGuard.isSafeInput("a".repeat(200)))
        assertFalse(SecurityGuard.isSafeInput("a".repeat(201)))
    }

    @Test
    fun `bloquea doble punto pero permite un solo punto`() {
        assertFalse(SecurityGuard.isSafeInput(".."))
        assertFalse(SecurityGuard.isSafeInput("../secreto"))
        assertFalse(SecurityGuard.isSafeInput("carpeta/../otra"))
        assertFalse(SecurityGuard.isSafeInput("archivo.."))
        assertTrue(SecurityGuard.isSafeInput("archivo.txt"))
    }

    @Test
    fun `acepta entradas validas normales`() {
        assertTrue(SecurityGuard.isSafeInput("a"))
        assertTrue(SecurityGuard.isSafeInput("usuario_123"))
    }
}
