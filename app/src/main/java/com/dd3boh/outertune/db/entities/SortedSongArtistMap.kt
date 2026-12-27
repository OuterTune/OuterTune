package com.dd3boh.outertune.db.entities

import androidx.room.ColumnInfo
import androidx.room.DatabaseView

@DatabaseView(
    viewName = "sorted_song_artist_map",
    // LIMIT -1 stops SQLite from flattening the view, so the ORDER BY survives when
    // Room joins the view with the artist table for the Song.artists relation.
    value = "SELECT * FROM song_artist_map ORDER BY position LIMIT -1")
data class SortedSongArtistMap(
    @ColumnInfo(index = true) val songId: String,
    @ColumnInfo(index = true) val artistId: String,
    val position: Int,
)
