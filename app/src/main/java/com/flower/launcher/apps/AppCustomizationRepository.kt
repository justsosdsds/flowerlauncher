package com.flower.launcher.apps

import android.content.Context

/** User-owned app customizations that should survive launcher restarts. */
data class AppCustomizations(
    /** Blacklisted apps are fully excluded from Search results and the app drawer. */
    val blockedComponentKeys: Set<String> = emptySet(),
    val aliases: Map<String, String> = emptyMap(),
)

class AppCustomizationRepository(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(): AppCustomizations {
        val legacyHidden = prefs.getStringSet(KEY_HIDDEN, emptySet()).orEmpty().toSet()
        val storedBlocked = prefs.getStringSet(KEY_BLOCKED, emptySet()).orEmpty().toSet()
        val blocked = storedBlocked + legacyHidden
        if (legacyHidden.isNotEmpty()) {
            // The old "hidden apps" feature was merged into the blacklist.
            prefs.edit().putStringSet(KEY_BLOCKED, blocked).remove(KEY_HIDDEN).apply()
        }
        val aliases = prefs.all
            .asSequence()
            .filter { (key, value) -> key.startsWith(ALIAS_PREFIX) && value is String }
            .associate { (key, value) -> key.removePrefix(ALIAS_PREFIX) to (value as String) }
        return AppCustomizations(
            blockedComponentKeys = blocked,
            aliases = aliases,
        )
    }

    fun setBlocked(current: AppCustomizations, componentKey: String, blocked: Boolean): AppCustomizations {
        if ((componentKey in current.blockedComponentKeys) == blocked) return current
        val updated = if (blocked) {
            current.blockedComponentKeys + componentKey
        } else {
            current.blockedComponentKeys - componentKey
        }
        prefs.edit().putStringSet(KEY_BLOCKED, updated).apply()
        return current.copy(blockedComponentKeys = updated)
    }

    fun setAlias(current: AppCustomizations, componentKey: String, alias: String?): AppCustomizations {
        val normalized = alias?.trim().orEmpty()
        if (current.aliases[componentKey].orEmpty() == normalized) return current
        val updated = current.aliases.toMutableMap().apply {
            if (normalized.isBlank()) remove(componentKey) else put(componentKey, normalized)
        }.toMap()

        prefs.edit().apply {
            if (normalized.isBlank()) remove(ALIAS_PREFIX + componentKey)
            else putString(ALIAS_PREFIX + componentKey, normalized)
        }.apply()

        return current.copy(aliases = updated)
    }

    private companion object {
        const val PREFS = "flower_app_customizations"
        const val KEY_HIDDEN = "hidden_components"
        const val KEY_BLOCKED = "blocked_components"
        const val ALIAS_PREFIX = "alias::"
    }
}
