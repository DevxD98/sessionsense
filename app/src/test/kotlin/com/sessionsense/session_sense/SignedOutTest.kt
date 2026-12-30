package com.sessionsense.session_sense

import org.junit.Assert.*
import org.junit.Test

class SignedOutTest {
    @Test fun onlyAnApiRejectionSignsOut() {
        assertTrue(signedOut(401, null))
        assertTrue(signedOut(403, "application/json; charset=utf-8"))
        assertFalse(signedOut(403, "text/html; charset=UTF-8")) // a Cloudflare challenge
        assertFalse(signedOut(403, null))
        listOf(200, 302, 429, 500, 503).forEach { assertFalse(signedOut(it, "application/json")) }
    }
}
