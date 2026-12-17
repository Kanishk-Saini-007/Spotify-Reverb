package com.example.spotifyreverb.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spotifyreverb.data.SampleData
import com.example.spotifyreverb.ui.theme.Ink

/**
 * Root of the redesign: one tab state, one player state, one mini dock.
 */
@Composable
fun ReverbApp(
    startTab: ReverbTab = ReverbTab.Home,
    startWithPlayer: Boolean = false
) {
    var tab by remember { mutableStateOf(startTab) }
    var playerOpen by remember { mutableStateOf(startWithPlayer) }
    var isPlaying by remember { mutableStateOf(true) }

    Box(
        Modifier
            .fillMaxSize()
            .background(Ink)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            Box(Modifier.weight(1f)) {
                when (tab) {
                    ReverbTab.Home -> HomeScreen(onOpenPlayer = { playerOpen = true })
                    ReverbTab.Search -> SearchScreen()
                    ReverbTab.Library -> LibraryScreen(onOpenPlayer = { playerOpen = true })
                    ReverbTab.Profile -> ProfileScreen()
                }
            }

            MiniDock(
                track = SampleData.nowPlaying,
                isPlaying = isPlaying,
                onOpen = { playerOpen = true },
                onToggle = { isPlaying = !isPlaying }
            )
            Spacer(Modifier.height(10.dp))

            Column(Modifier.navigationBarsPadding()) {
                ReverbBottomBar(selected = tab, onSelect = { tab = it })
            }
        }

        if (playerOpen) {
            NowPlayingScreen(
                isPlaying = isPlaying,
                onClose = { playerOpen = false },
                onToggle = { isPlaying = !isPlaying }
            )
        }
    }
}
