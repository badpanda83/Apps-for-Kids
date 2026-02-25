package com.brainbreak.data

import android.content.Context
import android.content.SharedPreferences

enum class Difficulty { EASY, MEDIUM, HARD }

class ParentSettings(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var pin: String
        get() = prefs.getString(KEY_PIN, DEFAULT_PIN) ?: DEFAULT_PIN
        set(value) = prefs.edit().putString(KEY_PIN, value).apply()

    var difficulty: Difficulty
        get() = Difficulty.valueOf(
            prefs.getString(KEY_DIFFICULTY, Difficulty.EASY.name) ?: Difficulty.EASY.name
        )
        set(value) = prefs.edit().putString(KEY_DIFFICULTY, value.name).apply()

    var intervalMinutes: Int
        get() = prefs.getInt(KEY_INTERVAL, DEFAULT_INTERVAL)
        set(value) = prefs.edit().putInt(KEY_INTERVAL, value).apply()

    var serviceEnabled: Boolean
        get() = prefs.getBoolean(KEY_SERVICE_ENABLED, false)
        set(value) = prefs.edit().putBoolean(KEY_SERVICE_ENABLED, value).apply()

    companion object {
        private const val PREFS_NAME = "brain_break_settings"
        private const val KEY_PIN = "pin"
        private const val KEY_DIFFICULTY = "difficulty"
        private const val KEY_INTERVAL = "interval_minutes"
        private const val KEY_SERVICE_ENABLED = "service_enabled"
        const val DEFAULT_PIN = "1234"
        const val DEFAULT_INTERVAL = 30
    }
}
