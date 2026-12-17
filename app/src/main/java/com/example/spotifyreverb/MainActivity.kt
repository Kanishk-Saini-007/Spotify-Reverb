package com.example.spotifyreverb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.spotifyreverb.ui.ReverbApp
import com.example.spotifyreverb.ui.theme.SpotifyReverbTheme

/**
 * Single activity app. Everything on screen is Compose, no XML layouts.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpotifyReverbTheme {
                ReverbApp()
            }
        }
    }
}
