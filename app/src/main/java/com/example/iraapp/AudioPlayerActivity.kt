package com.example.iraapp

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AudioPlayerActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_audio_player)

        val playButton = findViewById<Button>(R.id.playButton)

        playButton.setOnClickListener {
            playAudio()
        }
    }

    private fun playAudio() {
        // Release previous player if exists
        mediaPlayer?.release()

        // Create new MediaPlayer instance and start playing
        mediaPlayer = MediaPlayer.create(this, R.raw.sample_audio)
        mediaPlayer?.start()

        // Release mediaPlayer when done playing
        mediaPlayer?.setOnCompletionListener {
            it.release()
            mediaPlayer = null
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Release mediaPlayer if activity is destroyed
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
