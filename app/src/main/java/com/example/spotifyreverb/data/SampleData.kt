package com.example.spotifyreverb.data

import androidx.compose.ui.graphics.Color

/**
 * Cover art is drawn in code, so the app needs no images and no network.
 */
enum class ArtStyle(val start: Color, val end: Color) {
    Sunset(Color(0xFFF4552B), Color(0xFF8E1F4C)),
    Indigo(Color(0xFF5468FF), Color(0xFF1C2050)),
    Teal(Color(0xFF00C9A7), Color(0xFF0A3C46)),
    Amber(Color(0xFFFFC24B), Color(0xFFB0391C)),
    Violet(Color(0xFFB98BFF), Color(0xFF2A1250)),
    Mint(Color(0xFF39E58C), Color(0xFF0A3A28)),
    Rose(Color(0xFFFF5C8A), Color(0xFF3A0F3C)),
    Sky(Color(0xFF7BE0FF), Color(0xFF123A55))
}

data class Track(
    val title: String,
    val artist: String,
    val art: ArtStyle,
    val length: String = "3:24"
)

data class Collection(
    val title: String,
    val subtitle: String,
    val art: ArtStyle,
    val downloaded: Boolean = false
)

/**
 * Hardcoded sample library. Swap these lists for real data later.
 */
object SampleData {

    val nowPlaying = Track("Neon Hours", "Aria Vale", ArtStyle.Sunset, "3:48")

    val jumpBackIn = listOf(
        Track("Midnight Static", "Kavi Rao", ArtStyle.Indigo),
        Track("Paper Sky", "Half Moon Club", ArtStyle.Amber),
        Track("Slow Tide", "Sana Mirza", ArtStyle.Violet)
    )

    val madeForYou = listOf(
        Collection("Reverb Radio", "Aria Vale and more", ArtStyle.Amber),
        Collection("Daily Mix 1", "Kavi Rao, Vela", ArtStyle.Indigo),
        Collection("Chill Hours", "Lo-fi - 3 hr 20 min", ArtStyle.Teal),
        Collection("Discover Mix", "Updated Monday", ArtStyle.Mint)
    )

    val library = listOf(
        Collection("Liked Songs", "Playlist - 248 songs", ArtStyle.Mint, downloaded = true),
        Collection("Night Drive", "Playlist - 42 songs", ArtStyle.Violet),
        Collection("Lo-Fi Focus", "Playlist - 88 songs", ArtStyle.Sky),
        Collection("Reverb Radio", "Made for you - 50 songs", ArtStyle.Teal),
        Collection("Aria Vale", "Artist - 4 albums", ArtStyle.Sunset)
    )

    val recentlyAdded = listOf(
        Collection("Late Night Edits", "Playlist - 26 songs", ArtStyle.Rose),
        Collection("Paper Sky", "Album - Half Moon Club", ArtStyle.Amber)
    )

    val queue = listOf(
        Track("Midnight Static", "Kavi Rao", ArtStyle.Indigo, "3:24"),
        Track("Paper Sky", "Half Moon Club", ArtStyle.Amber, "4:02")
    )

    val genres = listOf(
        Collection("Pop", "", ArtStyle.Rose),
        Collection("Hip-hop", "", ArtStyle.Indigo),
        Collection("Chill", "", ArtStyle.Teal),
        Collection("Indie", "", ArtStyle.Amber),
        Collection("Rock", "", ArtStyle.Sunset),
        Collection("Podcasts", "", ArtStyle.Violet)
    )

    val chips = listOf("All", "Music", "Podcasts", "Offline")
}
