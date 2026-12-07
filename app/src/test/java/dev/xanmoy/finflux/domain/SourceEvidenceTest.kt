package dev.xanmoy.finflux.domain

import org.junit.Assert.*
import org.junit.Test

class SourceEvidenceTest {
    @Test fun stableFingerprint() {
        val e = SourceEvidence(SourceKind.SMS, "synthetic-1", 0, "abc")
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", e.payloadHash)
        assertNotEquals(e.payloadHash, e.copy(payload = "abcd").payloadHash)
    }
    @Test(expected = IllegalArgumentException::class)
    fun rejectsMissingIdentity() { SourceEvidence(SourceKind.SMS, "", 0, "abc") }
}
