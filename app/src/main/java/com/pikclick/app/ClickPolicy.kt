package com.pikclick.app

import java.util.Locale

object ClickPolicy {
    fun parseDelay(text: String): Float? = text.trim().replace(',', '.').toFloatOrNull()

    fun formatDelay(seconds: Float): String = String.format(Locale.US, "%.1f", seconds)

    fun isValidDelay(seconds: Float): Boolean =
        seconds.isFinite() && seconds in ClickSettings.MIN_DELAY_SECONDS..ClickSettings.MAX_DELAY_SECONDS

    fun safeDelay(seconds: Float): Float = when {
        !seconds.isFinite() -> ClickSettings.DEFAULT_DELAY_SECONDS
        else -> seconds.coerceIn(ClickSettings.MIN_DELAY_SECONDS, ClickSettings.MAX_DELAY_SECONDS)
    }
}

/** Invalidates callbacks from an earlier click sequence after cancel/restart. */
class ClickSequenceGate {
    private var current = 0

    fun begin(): Int = ++current

    fun invalidate() {
        current++
    }

    fun isCurrent(token: Int): Boolean = token == current
}

/** Stores the most recently observed bubble center for the next click attempt. */
class LatestClickTarget<T> {
    private var value: T? = null

    fun update(newValue: T): T {
        value = newValue
        return newValue
    }

    fun current(): T? = value

    fun clear() {
        value = null
    }
}
