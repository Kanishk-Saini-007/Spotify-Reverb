package com.example.spotifyreverb.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.spotifyreverb.data.Collection
import com.example.spotifyreverb.data.SampleData
import com.example.spotifyreverb.data.Track
import com.example.spotifyreverb.ui.theme.Ink
import com.example.spotifyreverb.ui.theme.NeonLime
import com.example.spotifyreverb.ui.theme.Surface
import com.example.spotifyreverb.ui.theme.TextMain
import com.example.spotifyreverb.ui.theme.SpotifyReverbTheme
import com.example.spotifyreverb.ui.theme.TextMuted

@Composable
fun HomeScreen(onOpenPlayer: () -> Unit) {
    var selectedChip by remember { mutableStateOf(0) }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 14.dp)
    ) {
        HomeHeader()

        ContinueCard(onOpen = onOpenPlayer)

        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .padding(top = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SampleData.chips.forEachIndexed { index, label ->
                ReverbChip(text = label, selected = index == selectedChip) {
                    selectedChip = index
                }
            }
        }

        Column(Modifier.padding(horizontal = 18.dp).padding(top = 18.dp)) {
            SectionHeader(title = "Jump back in", action = "See all", onAction = onOpenPlayer)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SampleData.jumpBackIn.forEach { track ->
                    TrackCard(track = track, modifier = Modifier.weight(1f), onClick = onOpenPlayer)
                }
            }
        }

        Column(Modifier.padding(horizontal = 18.dp).padding(top = 18.dp)) {
            SectionHeader(title = "Made for you", action = "See all", onAction = onOpenPlayer)
            SampleData.madeForYou.chunked(2).forEach { pair ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pair.forEach { item ->
                        CollectionTile(item = item, modifier = Modifier.weight(1f), onClick = onOpenPlayer)
                    }
                    if (pair.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeader() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 18.dp, top = 10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                text = "THURSDAY EVENING",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Pick up where\nyou left off",
                style = MaterialTheme.typography.displaySmall,
                color = TextMain
            )
        }
        Box(
            Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(NeonLime),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile",
                tint = Ink,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun ContinueCard(onOpen: () -> Unit) {
    val track = SampleData.nowPlaying
    val shape = RoundedCornerShape(20.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
            .padding(top = 14.dp)
            .clip(shape)
            .background(Brush.linearGradient(listOf(Color(0xFF1E2B00), Surface)))
            .border(1.dp, NeonLime.copy(alpha = 0.20f), shape)
            .clickable { onOpen() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Artwork(track.art, Modifier.size(64.dp), corner = 16.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = "CONTINUE LISTENING",
                style = MaterialTheme.typography.labelSmall,
                color = NeonLime
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = track.title,
                fontSize = 16.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = track.artist + " - 1:12 left",
                fontSize = 11.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(9.dp))
            ProgressLine(progress = 0.58f)
        }
        Spacer(Modifier.width(12.dp))
        PlayCircle(size = 42.dp, glyphSize = 17.dp, isPlaying = true, onClick = onOpen)
    }
}

@Composable
private fun TrackCard(track: Track, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(modifier.clickable { onClick() }) {
        Artwork(track.art, Modifier.fillMaxWidth().aspectRatio(1f))
        Spacer(Modifier.height(8.dp))
        Text(
            text = track.title,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = TextMain,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = track.artist,
            fontSize = 10.5.sp,
            color = TextMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun CollectionTile(item: Collection, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier
            .clip(shape)
            .background(Surface)
            .border(1.dp, Color.White.copy(alpha = 0.06f), shape)
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Artwork(item.art, Modifier.size(44.dp), corner = 11.dp)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = item.subtitle,
                fontSize = 10.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0B0D)
@Composable
private fun HomeScreenPreview() {
    SpotifyReverbTheme {
        HomeScreen(onOpenPlayer = {})
    }
}
