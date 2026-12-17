package com.example.spotifyreverb.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotifyreverb.data.ArtStyle
import com.example.spotifyreverb.data.Collection
import com.example.spotifyreverb.data.Track
import com.example.spotifyreverb.ui.theme.ChipText
import com.example.spotifyreverb.ui.theme.Ink
import com.example.spotifyreverb.ui.theme.NeonLime
import com.example.spotifyreverb.ui.theme.Surface
import com.example.spotifyreverb.ui.theme.TextMain
import com.example.spotifyreverb.ui.theme.TextMuted

/**
 * Cover art drawn from two colours plus two soft circles.
 * No image files, nothing to download.
 */
@Composable
fun Artwork(style: ArtStyle, modifier: Modifier = Modifier, corner: Dp = 16.dp) {
    BoxWithConstraints(
        modifier
            .clip(RoundedCornerShape(corner))
            .background(Brush.linearGradient(listOf(style.start, style.end)))
    ) {
        val side = maxWidth
        Box(
            Modifier
                .align(Alignment.TopEnd)
                .size(side * 0.78f)
                .offset(x = side * 0.20f, y = -side * 0.18f)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.14f))
        )
        Box(
            Modifier
                .align(Alignment.BottomStart)
                .size(side * 0.46f)
                .offset(x = -side * 0.12f, y = side * 0.14f)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.20f))
        )
    }
}

@Composable
fun PauseGlyph(size: Dp, tint: Color = Ink) {
    Row(horizontalArrangement = Arrangement.spacedBy(size * 0.16f)) {
        Box(
            Modifier
                .width(size * 0.24f)
                .height(size)
                .clip(RoundedCornerShape(size * 0.08f))
                .background(tint)
        )
        Box(
            Modifier
                .width(size * 0.24f)
                .height(size)
                .clip(RoundedCornerShape(size * 0.08f))
                .background(tint)
        )
    }
}

@Composable
fun SkipGlyph(isNext: Boolean, tint: Color, size: Dp = 26.dp) {
    Canvas(Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val triangle = Path().apply {
            if (isNext) {
                moveTo(0f, 0f)
                lineTo(w * 0.58f, h / 2f)
                lineTo(0f, h)
            } else {
                moveTo(w, 0f)
                lineTo(w * 0.42f, h / 2f)
                lineTo(w, h)
            }
            close()
        }
        drawPath(triangle, color = tint)
        if (isNext) {
            drawRect(color = tint, topLeft = Offset(w * 0.66f, 0f), size = Size(w * 0.16f, h))
        } else {
            drawRect(color = tint, topLeft = Offset(w * 0.18f, 0f), size = Size(w * 0.16f, h))
        }
    }
}

@Composable
fun PlayCircle(
    size: Dp,
    glyphSize: Dp,
    isPlaying: Boolean,
    onClick: () -> Unit = {}
) {
    Box(
        Modifier
            .size(size)
            .clip(CircleShape)
            .background(NeonLime)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (isPlaying) {
            PauseGlyph(glyphSize)
        } else {
            Icon(
                imageVector = Icons.Filled.PlayArrow,
                contentDescription = "Play",
                tint = Ink,
                modifier = Modifier.size(glyphSize)
            )
        }
    }
}

@Composable
fun EqBars(tint: Color = NeonLime) {
    Row(
        Modifier.height(9.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        listOf(4, 9, 6).forEach { barHeight ->
            Box(
                Modifier
                    .width(2.2.dp)
                    .height(barHeight.dp)
                    .clip(RoundedCornerShape(1.dp))
                    .background(tint)
            )
        }
    }
}

@Composable
fun ProgressLine(progress: Float, modifier: Modifier = Modifier, height: Dp = 3.dp) {
    Box(
        modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(height / 2))
            .background(Color.White.copy(alpha = 0.13f))
    ) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress)
                .clip(RoundedCornerShape(height / 2))
                .background(NeonLime)
        )
    }
}

@Composable
fun SectionHeader(title: String, action: String? = null, onAction: () -> Unit = {}) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = TextMain,
            modifier = Modifier.weight(1f)
        )
        if (action != null) {
            Text(
                text = action,
                style = MaterialTheme.typography.bodyMedium,
                color = NeonLime,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onAction() }
            )
        }
    }
}

@Composable
fun ReverbChip(text: String, selected: Boolean, onClick: () -> Unit = {}) {
    val shape = RoundedCornerShape(15.dp)
    Box(
        Modifier
            .clip(shape)
            .background(if (selected) NeonLime else Surface)
            .border(1.dp, if (selected) NeonLime else Color.White.copy(alpha = 0.08f), shape)
            .clickable { onClick() }
            .padding(horizontal = 13.dp, vertical = 7.dp)
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) Ink else ChipText
        )
    }
}

@Composable
fun DownloadBadge() {
    Row(
        Modifier
            .padding(top = 5.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(NeonLime.copy(alpha = 0.10f))
            .padding(horizontal = 6.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.KeyboardArrowDown,
            contentDescription = null,
            tint = NeonLime,
            modifier = Modifier.size(10.dp)
        )
        Spacer(Modifier.width(3.dp))
        Text(
            text = "DOWNLOADED",
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = NeonLime
        )
    }
}

@Composable
fun CollectionRow(item: Collection, onPlay: () -> Unit = {}) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Artwork(item.art, Modifier.size(54.dp), corner = 14.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = item.subtitle,
                fontSize = 10.5.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (item.downloaded) {
                DownloadBadge()
            }
        }
        Spacer(Modifier.width(10.dp))
        PlayCircle(size = 34.dp, glyphSize = 13.dp, isPlaying = false, onClick = onPlay)
    }
}

enum class ReverbTab(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Filled.Home),
    Search("Search", Icons.Filled.Search),
    Library("Library", Icons.Filled.List),
    Profile("Profile", Icons.Filled.Person)
}

@Composable
fun ReverbBottomBar(selected: ReverbTab, onSelect: (ReverbTab) -> Unit) {
    Column(Modifier.fillMaxWidth().background(Ink)) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.07f))
        )
        Row(
            Modifier
                .fillMaxWidth()
                .height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ReverbTab.values().forEach { tab ->
                val active = tab == selected
                Column(
                    Modifier
                        .weight(1f)
                        .clickable { onSelect(tab) },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.label,
                        tint = if (active) NeonLime else TextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = tab.label,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (active) NeonLime else TextMuted
                    )
                    Spacer(Modifier.height(3.dp))
                    Box(
                        Modifier
                            .size(4.dp)
                            .clip(CircleShape)
                            .background(if (active) NeonLime else Color.Transparent)
                    )
                }
            }
        }
    }
}

@Composable
fun MiniDock(
    track: Track,
    isPlaying: Boolean,
    onOpen: () -> Unit,
    onToggle: () -> Unit
) {
    val shape = RoundedCornerShape(30.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(shape)
            .background(Surface)
            .border(1.dp, NeonLime.copy(alpha = 0.26f), shape)
            .clickable { onOpen() }
            .padding(horizontal = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Artwork(track.art, Modifier.size(44.dp), corner = 22.dp)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = track.title,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                EqBars()
                Spacer(Modifier.width(5.dp))
                Text(
                    text = track.artist,
                    fontSize = 10.sp,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        PlayCircle(size = 40.dp, glyphSize = 15.dp, isPlaying = isPlaying, onClick = onToggle)
    }
}
