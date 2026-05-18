package com.iosglass.keyboard.model

enum class KeyboardLayoutType {
    QWERTY, SYMBOLS, NUMBERS
}

data class KeyboardUIState(
    val layoutType: KeyboardLayoutType = KeyboardLayoutType.QWERTY,
    val isShifted: Boolean = false,
    val isCapsLock: Boolean = false,
    val suggestions: List<String> = emptyList(),
    val blurIntensity: Float = 25f,
    val transparency: Float = 0.5f,
    val keyboardHeight: Int = 280, // dp
    val hapticEnabled: Boolean = true,
    val soundEnabled: Boolean = true
)
