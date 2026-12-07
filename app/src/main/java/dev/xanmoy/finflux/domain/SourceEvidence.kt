package dev.xanmoy.finflux.domain

import java.security.MessageDigest

enum class SourceKind { SMS, EMAIL, STATEMENT, MANUAL }

data class SourceEvidence(
    val source: SourceKind,
    val externalId: String,
    val capturedAtMillis: Long,
    val payload: String
) {
    init { require(externalId.isNotBlank()); require(capturedAtMillis >= 0) }
    val payloadHash: String
        get() = MessageDigest.getInstance("SHA-256")
            .digest(payload.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it.toInt() and 255) }
}
