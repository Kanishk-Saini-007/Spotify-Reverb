package com.example.spotifyreverb.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.spotifyreverb.data.SampleData
import com.example.spotifyreverb.ui.theme.Surface
import com.example.spotifyreverb.ui.theme.TextMain

@Composable
fun LibraryScreen(onOpenPlayer: () -> Unit) {
    var selectedChip by remember { mutableStateOf(0) }
    val filters = listOf("Playlists", "Artists", "Albums", "Downloaded")

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 14.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 18.dp, end = 18.dp, top = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Your Library",
                style = MaterialTheme.typography.displaySmall,
                color = TextMain,
                modifier = Modifier.weight(1f)
            )
            Box(
                Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Surface)
                    .border(1.dp, Color.White.copy(alpha = 0.08f), CircleShape)
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Create playlist",
                    tint = TextMain,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .padding(top = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filters.forEachIndexed { index, label ->
                ReverbChip(text = label, selected = index == selectedChip) {
                    selectedChip = index
                }
            }
        }

        Column(Modifier.padding(horizontal = 18.dp).padding(top = 14.dp)) {
            SampleData.library.forEach { item ->
                CollectionRow(item = item, onPlay = onOpenPlayer)
            }
        }

        Column(Modifier.padding(horizontal = 18.dp).padding(top = 6.dp)) {
            SectionHeader(title = "Recently added", action = "See all", onAction = onOpenPlayer)
            SampleData.recentlyAdded.forEach { item ->
                CollectionRow(item = item, onPlay = onOpenPlayer)
            }
        }
    }
}
