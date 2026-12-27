package com.dd3boh.outertune.db.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RawQuery
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import androidx.sqlite.db.SimpleSQLiteQuery
import androidx.sqlite.db.SupportSQLiteQuery
import com.dd3boh.outertune.constants.AlbumFilter
import com.dd3boh.outertune.constants.AlbumSortType
import com.dd3boh.outertune.db.entities.Album
import com.dd3boh.outertune.db.entities.AlbumArtistMap
import com.dd3boh.outertune.db.entities.AlbumEntity
import com.dd3boh.outertune.db.entities.AlbumWithSongs
import com.dd3boh.outertune.db.entities.Song
import com.dd3boh.outertune.db.entities.SongAlbumMap
import com.dd3boh.outertune.extensions.reversed
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

/*
 * Logic related to albums entities and their mapping
 */

@Dao
interface AlbumsDao : ArtistsDao {

    // region Gets
    @Transaction
    @Query("""
        SELECT album.*, count(song.dateDownload) downloadCount
        FROM album
            LEFT JOIN song ON song.albumId = album.id
        WHERE album.id = :id
        GROUP BY album.id
    """)
    fun album(id: String): Flow<Album?>

    @Query("SELECT * FROM album WHERE id = :id")
    fun albumById(id: String): AlbumEntity?

    @Query("SELECT count(*) FROM song_album_map WHERE albumId = :id")
    fun getAlbumSongCount(id: String): Int

    @Transaction
    @Query("""
        SELECT album.*, count(song.dateDownload) downloadCount
        FROM album
            LEFT JOIN song ON song.albumId = album.id
        WHERE album.title LIKE '%' || :query || '%' AND (song.inLibrary IS NOT NULL OR song.dateDownload IS NOT NULL)
        GROUP BY album.id
        LIMIT :previewSize
    """)
    fun searchAlbums(query: String, previewSize: Int = Int.MAX_VALUE): Flow<List<Album>>

    @Transaction
    @Query("""
        SELECT *
        FROM album
        WHERE album.title LIKE '%' || :query || '%'
        LIMIT :previewSize
    """)
    fun albumsByNameFuzzy(query: String, previewSize: Int = Int.MAX_VALUE): List<AlbumEntity>

    @Transaction
    @Query("""
        SELECT * FROM album
        ORDER BY album.title ASC
    LIMIT :previewSize""")
    fun allAlbumsByName(previewSize: Int = Int.MAX_VALUE): List<AlbumEntity>

    @Transaction
    @Query("UPDATE song_album_map SET albumId = :newId WHERE albumId = :oldId")
    fun updateSongAlbumMap(oldId: String, newId: String)

    @Query(
        """
        DELETE FROM album
        WHERE NOT EXISTS (
            SELECT 1
            FROM song_album_map
            WHERE song_album_map.albumId = :albumId
        )
        AND id = :albumId
    """
    )
    fun safeDeleteAlbum(albumId: String)

    fun albumWithSongs(albumId: String): Flow<AlbumWithSongs?> = combine(
        album(albumId),
        albumSongs(albumId)
    ) { album, songs ->
        album?.let { AlbumWithSongs(it.album, it.artists, songs, it.downloadCount) }
    }

    @Transaction
    @Query(
        """
        SELECT song.* FROM song
        JOIN song_album_map ON song.id = song_album_map.songId
        WHERE song_album_map.albumId = :albumId
        ORDER BY
            CASE WHEN song.discNumber IS NULL OR song.discNumber <= 0 THEN 1 ELSE song.discNumber END ASC,
            CASE WHEN song.trackNumber IS NULL OR song.trackNumber <= 0 THEN 2147483647 ELSE song.trackNumber END ASC,
            CASE WHEN song_album_map.`index` IS NULL OR song_album_map.`index` <= 0 THEN 2147483647 ELSE song_album_map.`index` END ASC,
            song.title COLLATE NOCASE ASC,
            song.id ASC
        """
    )
    fun albumSongs(albumId: String): Flow<List<Song>>

    @Transaction
    @Query("""
        SELECT album.*, count(song.dateDownload) downloadCount
        FROM album
            JOIN song ON album.id = song.albumId
            JOIN event ON song.id = event.songId
        WHERE event.timestamp > :fromTimeStamp
        GROUP BY album.id
        ORDER BY SUM(event.playTime) DESC
        LIMIT :limit OFFSET :offset;
    """)
    fun mostPlayedAlbums(fromTimeStamp: Long, limit: Int = 6, offset: Int = 0): Flow<List<Album>>

    @Transaction
    @Query("""
        SELECT album.*, count(song.dateDownload) downloadCount
        FROM album_artist_map 
            JOIN album ON album_artist_map.albumId = album.id
            JOIN song ON album_artist_map.albumId = song.albumId
        WHERE artistId = :artistId
        GROUP BY album.id
        LIMIT :previewSize
    """)
    fun artistAlbumsPreview(artistId: String, previewSize: Int = 6): Flow<List<Album>>

    @RawQuery(observedEntities = [AlbumEntity::class])
    fun _getAlbum(query: SupportSQLiteQuery): Flow<List<Album>>

    fun albums(filter: AlbumFilter, sortType: AlbumSortType, descending: Boolean): Flow<List<Album>> {
        val orderBy = when (sortType) {
            AlbumSortType.CREATE_DATE -> "album.rowId ASC"
            AlbumSortType.NAME -> "album.title COLLATE NOCASE ASC"
            AlbumSortType.ARTIST -> """(
                                        SELECT LOWER(GROUP_CONCAT(name, ''))
                                        FROM artist
                                        WHERE id IN (SELECT artistId FROM album_artist_map WHERE albumId = album.id)
                                        ORDER BY name
                                    ) COLLATE NOCASE ASC"""
            AlbumSortType.YEAR -> "album.year ASC"
            AlbumSortType.SONG_COUNT -> "album.songCount ASC"
            AlbumSortType.LENGTH -> "album.duration ASC"
        }

        val where = when (filter) {
            AlbumFilter.DOWNLOADED -> "song.dateDownload IS NOT NULL"
            AlbumFilter.LIBRARY -> "song.inLibrary IS NOT NULL"
            AlbumFilter.LIKED -> "album.bookmarkedAt IS NOT NULL"
        }

        val query = SimpleSQLiteQuery("""
            SELECT album.*, count(song.dateDownload) downloadCount
            FROM album
                LEFT JOIN song_album_map ON album.id = song_album_map.albumId
                LEFT JOIN song ON song.id = song_album_map.songId
            WHERE $where
            GROUP BY album.id
            ORDER BY $orderBy
        """)

        return _getAlbum(query).map { it.reversed(descending) }
    }

    fun albumsInLibraryAsc() = albums(AlbumFilter.LIBRARY, AlbumSortType.CREATE_DATE, false)
    fun albumsLikedAsc() = albums(AlbumFilter.LIKED, AlbumSortType.CREATE_DATE, false)

    @Query("SELECT * FROM album WHERE title = :name")
    fun albumsByName(name: String): AlbumEntity?

    @Transaction
    @Query(
        """
        SELECT song.*
        FROM (SELECT n.songId      AS eid,
                     SUM(playTime) AS oldPlayTime,
                     newPlayTime
              FROM event
                       JOIN
                   (SELECT songId, SUM(playTime) AS newPlayTime
                    FROM event
                    WHERE timestamp > (:now - 86400000 * 30 * 1)
                    GROUP BY songId
                    ORDER BY newPlayTime) as n
                   ON event.songId = n.songId
              WHERE timestamp < (:now - 86400000 * 30 * 1)
              GROUP BY n.songId
              ORDER BY oldPlayTime) AS t
                 JOIN song on song.id = t.eid
        WHERE 0.2 * t.oldPlayTime > t.newPlayTime
        LIMIT 100
    """
    )
    fun forgottenFavorites(now: Long = System.currentTimeMillis()): Flow<List<Song>>
    @Transaction
    @Query(
        """
        SELECT song.*
        FROM event
                 JOIN
             song ON event.songId = song.id
        WHERE event.timestamp > (:now - 86400000 * 7 * 2)
        GROUP BY song.albumId
        HAVING song.albumId IS NOT NULL
        ORDER BY sum(event.playTime) DESC
        LIMIT :limit
        OFFSET :offset
        """,
    )
    fun recommendedAlbum(
        now: Long = System.currentTimeMillis(),
        limit: Int = 5,
        offset: Int = 0,
    ): Flow<List<Song>>
    // endregion

    // region Inserts
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(album: AlbumEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(map: SongAlbumMap)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(map: AlbumArtistMap)

    // endregion

    // region Updates
    @Update
    fun update(album: AlbumEntity)

    @Upsert
    fun upsert(album: AlbumEntity)

    @Upsert
    fun upsert(map: SongAlbumMap)

    /**
     * Set artistId
     */
    @Transaction
    @Query("UPDATE album_artist_map SET artistId = :newId WHERE artistId = :oldId")
    fun updateAlbumArtistMap(oldId: String, newId: String)

    @Transaction
    @Query("DELETE FROM song_artist_map WHERE songId = :songID")
    fun unlinkSongArtists(songID: String)

    @Transaction
    @Query("DELETE FROM song_album_map WHERE songId = :songID")
    fun unlinkSongAlbums(songID: String)

    @Transaction
    @Query("DELETE FROM song_genre_map WHERE songId = :songID")
    fun unlinkSongGenres(songID: String)
    // endregion

    // region Deletes
    @Delete
    fun delete(album: AlbumEntity)

    @Transaction
    @Query("DELETE FROM album")
    fun nukeAlbums()
    // endregion
}