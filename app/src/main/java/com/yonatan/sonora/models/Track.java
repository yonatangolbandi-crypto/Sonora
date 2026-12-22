package com.yonatan.sonora.models;

import java.io.Serializable;

/**
 * מחלקה המייצגת רצועת שיר (Track) במערכת SONORA, כולל תמיכה במזהה Spotify Web API.
 * יורשת מ-{@link Song} עבור ארכיטקטורת OOP נקייה של דיאגרמת מחלקות UML.
 *
 * OOP Model representing a Music Track with Spotify Web API integration.
 */
public class Track extends Song implements Serializable {

    private static final long serialVersionUID = 1L;

    private String spotifyId;
    private long durationMs;
    private boolean isExplicit;

    public Track() {
        super();
        this.spotifyId = "";
        this.durationMs = 180000L;
        this.isExplicit = false;
    }

    public Track(String id, String title, String artist, String coverUrl,
                 int releaseYear, String genre, double averageRating, int ratingsCount,
                 int trackNumber, int durationSeconds, String albumTitle, String previewUrl) {
        super(id, title, artist, coverUrl, releaseYear, genre, averageRating, ratingsCount, trackNumber, durationSeconds, albumTitle, previewUrl);
        this.spotifyId = id;
        this.durationMs = durationSeconds * 1000L;
        this.isExplicit = false;
    }

    public String getSpotifyId() {
        return (spotifyId == null || spotifyId.isEmpty()) ? getId() : spotifyId;
    }

    public void setSpotifyId(String spotifyId) {
        this.spotifyId = spotifyId;
        setId(spotifyId);
    }

    public long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(long durationMs) {
        this.durationMs = durationMs;
        setDurationSeconds((int) (durationMs / 1000));
    }

    public boolean isExplicit() {
        return isExplicit;
    }

    public void setExplicit(boolean explicit) {
        isExplicit = explicit;
    }
}
