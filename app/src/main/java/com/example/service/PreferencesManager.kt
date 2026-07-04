package com.example.service

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("gombe360_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        private const val KEY_FAVORITES = "favorites_list"
    }

    var isOnboardingCompleted: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false)
        set(value) = prefs.edit().putBoolean(KEY_ONBOARDING_COMPLETED, value).apply()

    fun isFavorite(id: String): Boolean {
        val favoritesSet = prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
        return favoritesSet.contains(id)
    }

    fun toggleFavorite(id: String): Boolean {
        val favoritesSet = (prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()).toMutableSet()
        val isFav = if (favoritesSet.contains(id)) {
            favoritesSet.remove(id)
            false
        } else {
            favoritesSet.add(id)
            true
        }
        prefs.edit().putStringSet(KEY_FAVORITES, favoritesSet).apply()
        return isFav
    }

    fun getFavorites(): Set<String> {
        return prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
    }
}
