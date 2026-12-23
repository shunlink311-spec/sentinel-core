package com.tecsup.sentinelcore

object SecurityGuard {
    fun isSafeInput(input: String?): Boolean {
        if (input.isNullOrBlank()) return false
        return input.length <= 200 && !input.contains("..")
    }

    fun logSafe(tag: String, message: String, isDebug: Boolean) {
        if (isDebug) {
            android.util.Log.d(tag, message)
        }
    }
}
