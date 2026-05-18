package com.iosglass.keyboard.engine

import android.content.Context

class SuggestionEngine(context: Context) {
    // Simple offline dictionary for demonstration. 
    // In a full production app, this would load from a local Room database or a large binary file.
    private val localDictionary = listOf(
        "the", "be", "to", "of", "and", "a", "in", "that", "have", "I",
        "it", "for", "not", "on", "with", "he", "as", "you", "do", "at",
        "hello", "keyboard", "android", "glass", "apple", "iphone", "google",
        "typing", "smooth", "premium", "offline", "intelligence", "future"
    )

    fun getSuggestions(input: String): List<String> {
        if (input.isEmpty()) return emptyList()
        return localDictionary
            .filter { it.startsWith(input, ignoreCase = true) }
            .take(3)
    }
}
