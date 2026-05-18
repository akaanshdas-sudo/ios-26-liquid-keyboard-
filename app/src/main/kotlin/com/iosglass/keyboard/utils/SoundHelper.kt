package com.iosglass.keyboard.utils

import android.content.Context
import android.media.AudioManager
import android.view.KeyEvent

class SoundHelper(context: Context) {
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    fun playClickSound(keyCode: Int) {
        val soundType = when (keyCode) {
            KeyEvent.KEYCODE_ENTER -> AudioManager.FX_FOCUS_NAVIGATION_UP
            KeyEvent.KEYCODE_DEL -> AudioManager.FX_KEYPRESS_DELETE
            KeyEvent.KEYCODE_SPACE -> AudioManager.FX_KEYPRESS_SPACEBAR
            else -> AudioManager.FX_KEYPRESS_STANDARD
        }
        audioManager.playSoundEffect(soundType)
    }
}
