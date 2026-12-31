package com.fnmusic.tv.ui

import com.fnmusic.tv.core.model.Artist
import com.fnmusic.tv.core.model.CollectionGuid
import com.fnmusic.tv.core.model.Track
import com.fnmusic.tv.core.model.TrackGuid
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchResultFocusTargetTest {
    private fun artist(guid: String) = Artist(
        guid = CollectionGuid(guid),
        name = "歌手",
        coverId = null,
    )

    private fun track(
        guid: String,
        isCue: Boolean = false,
        accessStatus: Int? = null,
    ) = Track(
        guid = TrackGuid(guid),
        title = "歌曲",
        artistName = "歌手",
        albumName = "专辑",
        coverId = null,
        durationMs = 180_000,
        isCue = isCue,
        accessStatus = accessStatus,
    )

    @Test fun `first focus target follows search result layout`() {
        val target = searchResultFocusTarget(
            artists = listOf(artist("artist-1")),
            tracks = listOf(track("track-1")),
        )

        assertEquals("artist-1", target.artistGuid)
        assertEquals(null, target.trackGuid)
        assertTrue(target.hasTarget)
    }

    @Test fun `first playable song is selected when there are no artists`() {
        val target = searchResultFocusTarget(
            artists = emptyList(),
            tracks = listOf(
                track("unplayable-cue", isCue = true),
                track("unplayable-access", accessStatus = 1),
                track("playable"),
            ),
        )

        assertEquals(null, target.artistGuid)
        assertEquals("playable", target.trackGuid)
        assertTrue(target.hasTarget)
    }

    @Test fun `no focus target when no result can be selected`() {
        val target = searchResultFocusTarget(
            artists = emptyList(),
            tracks = listOf(track("unplayable", accessStatus = 1)),
        )

        assertFalse(target.hasTarget)
    }
}
