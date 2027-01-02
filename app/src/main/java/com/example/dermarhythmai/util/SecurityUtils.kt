package com.example.dermarhythmai.util

import java.security.MessageDigest
import java.security.SecureRandom

/**
 * Local hashing utility so diary PINs and demo credentials are never stored in plain text.
 * NOTE: This is intended for local prototype demonstration only — production authentication
 * must use a secure server-side backend (e.g., Argon2/bcrypt over HTTPS).
 */
object SecurityUtils {

    fun generateSaltHex(byteCount: Int = 16): String {
        val bytes = ByteArray(byteCount)
        SecureRandom().nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun hashWithSalt(secret: String, saltHex: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val input = "$saltHex:$secret".toByteArray(Charsets.UTF_8)
        return digest.digest(input).joinToString("") { "%02x".format(it) }
    }

    fun verify(secret: String, saltHex: String, expectedHash: String): Boolean {
        val actual = hashWithSalt(secret, saltHex)
        return MessageDigest.isEqual(
            actual.toByteArray(Charsets.UTF_8),
            expectedHash.toByteArray(Charsets.UTF_8)
        )
    }
}
