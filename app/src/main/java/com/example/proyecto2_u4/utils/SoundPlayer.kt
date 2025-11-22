package com.example.proyecto2_u4.utils

import android.content.Context
import android.media.MediaPlayer

/** Esta clase permite reproducir sonidos en el dispositivo. */

object SoundPlayer {
    private var mediaPlayer: MediaPlayer? = null

    fun play(context: Context, resId: Int) {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(context, resId)
        mediaPlayer?.setOnCompletionListener {
            it.release()
        }
        mediaPlayer?.start()
    }
}