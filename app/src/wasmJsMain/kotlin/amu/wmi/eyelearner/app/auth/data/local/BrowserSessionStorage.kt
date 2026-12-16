@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package amu.wmi.eyelearner.app.auth.data.local

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import kotlin.js.Promise
import kotlinx.browser.window
import kotlinx.serialization.json.Json
import org.khronos.webgl.ArrayBuffer

private const val SESSION_KEY = "eyelearner.auth.session.v1"
private const val ENCRYPTION_KEY = "eyelearner.auth.key.v1"

class BrowserSessionStorage : SessionStorage {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun read(): Session? {
        val encrypted = window.localStorage.getItem(SESSION_KEY) ?: return null
        return try {
            val parts = encrypted.split('.')
            require(parts.size == 2)
            val plaintext = decryptSession(parts[0], parts[1], window.localStorage.getItem(ENCRYPTION_KEY))
            if (plaintext == null) {
                clear()
                return null
            }
            json.decodeFromString(Session.serializer(), plaintext)
        } catch (_: Throwable) {
            clear()
            null
        }
    }

    override suspend fun write(session: Session) {
        val plaintext = json.encodeToString(Session.serializer(), session)
        val existingKey = window.localStorage.getItem(ENCRYPTION_KEY)
        val result = encryptSession(plaintext, existingKey)
        window.localStorage.setItem(ENCRYPTION_KEY, result.encodedKey)
        window.localStorage.setItem(SESSION_KEY, "${result.iv}.${result.ciphertext}")
    }

    override suspend fun clear() {
        window.localStorage.removeItem(SESSION_KEY)
        window.localStorage.removeItem(ENCRYPTION_KEY)
    }
}

private external interface EncryptedSession : JsAny {
    val iv: String
    val ciphertext: String
    val encodedKey: String
}

@JsFun("(iv) => btoa(String.fromCharCode(...new Uint8Array(iv)))")
private external fun encodeBase64(iv: ArrayBuffer): String

@JsFun("""
    (base64) => {
        const bytes = Uint8Array.from(atob(base64), character => character.charCodeAt(0));
        return bytes.buffer.slice(bytes.byteOffset, bytes.byteOffset + bytes.byteLength);
    }
""")
private external fun decodeBase64(base64: String): ArrayBuffer

@JsFun("() => window.crypto.getRandomValues(new Uint8Array(12)).buffer")
private external fun generateIv(): ArrayBuffer

@JsFun("(key, extractable) => window.crypto.subtle.importKey('raw', key, { name: 'AES-GCM' }, extractable, ['encrypt', 'decrypt'])")
private external fun importKey(key: ArrayBuffer, extractable: Boolean): Promise<JsAny>

@JsFun("() => window.crypto.subtle.generateKey({ name: 'AES-GCM', length: 256 }, true, ['encrypt', 'decrypt'])")
private external fun generateKey(): Promise<JsAny>

@JsFun("(key) => window.crypto.subtle.exportKey('raw', key)")
private external fun exportKey(key: JsAny): Promise<ArrayBuffer>

@JsFun("(iv, key, data) => window.crypto.subtle.encrypt({ name: 'AES-GCM', iv }, key, data)")
private external fun encrypt(iv: ArrayBuffer, key: JsAny, data: ArrayBuffer): Promise<ArrayBuffer>

@JsFun("(iv, key, data) => window.crypto.subtle.decrypt({ name: 'AES-GCM', iv }, key, data)")
private external fun decrypt(iv: ArrayBuffer, key: JsAny, data: ArrayBuffer): Promise<ArrayBuffer>

private suspend fun encryptSession(plaintext: String, existingKey: String?): EncryptedSession {
    val key = if (existingKey == null) generateKey().await() else importKey(decodeBase64(existingKey), true).await()
    val rawKey = exportKey(key).await()
    val iv = generateIv()
    val ciphertext = encrypt(iv, key, stringToBuffer(plaintext)).await()
    return encryptedSession(encodeBase64(iv), encodeBase64(ciphertext), encodeBase64(rawKey))
}

private suspend fun decryptSession(iv: String, ciphertext: String, encodedKey: String?): String? {
    if (encodedKey == null) return null
    val key = importKey(decodeBase64(encodedKey), false).await()
    val plaintext = decrypt(decodeBase64(iv), key, decodeBase64(ciphertext)).await()
    return bufferToString(plaintext)
}

@JsFun("(value) => new TextEncoder().encode(value).buffer")
private external fun stringToBuffer(value: String): ArrayBuffer

@JsFun("(value) => new TextDecoder().decode(value)")
private external fun bufferToString(value: ArrayBuffer): String

@JsFun("(iv, ciphertext, encodedKey) => ({ iv, ciphertext, encodedKey })")
private external fun encryptedSession(iv: String, ciphertext: String, encodedKey: String): EncryptedSession

private suspend fun <T : JsAny> Promise<T>.await(): T = suspendCoroutine { continuation ->
    then(
        { value -> continuation.resume(value); null },
        { error -> continuation.resumeWithException(Exception(error.toString())); null },
    )
}
