package com.yonatan.sonora.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Spotify Web API /v1/search Response DTO.
 */
public class SpotifySearchResponse {

    @SerializedName("albums")
    private AlbumContainer albums;

    @SerializedName("tracks")
    private TrackContainer tracks;

    public AlbumContainer getAlbums() {
        return albums;
    }

    public TrackContainer getTracks() {
        return tracks;
    }

    public static class AlbumContainer {
        @SerializedName("items")
        private List<SpotifyAlbumItem> items;

        public List<SpotifyAlbumItem> getItems() {
            return items;
        }
    }

    public static class TrackContainer {
        @SerializedName("items")
        private List<SpotifyTrackItem> items;

        public List<SpotifyTrackItem> getItems() {
            return items;
        }
    }

    public static class SpotifyAlbumItem {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("album_type")
        private String albumType;

        @SerializedName("release_date")
        private String releaseDate;

        @SerializedName("total_tracks")
        private int totalTracks;

        @SerializedName("artists")
        private List<SpotifyArtistItem> artists;

        @SerializedName("images")
        private List<SpotifyImageItem> images;

        public String getId() { return id; }
        public String getName() { return name; }
        public String getAlbumType() { return albumType; }
        public String getReleaseDate() { return releaseDate; }
        public int getTotalTracks() { return totalTracks; }
        public List<SpotifyArtistItem> getArtists() { return artists; }
        public List<SpotifyImageItem> getImages() { return images; }

        public String getPrimaryArtistName() {
            if (artists != null && !artists.isEmpty()) {
                return artists.get(0).getName();
            }
            return "Unknown Artist";
        }

        public String getCoverUrl() {
            if (images != null && !images.isEmpty()) {
                return images.get(0).getUrl();
            }
            return "";
        }
    }

    public static class SpotifyTrackItem {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("duration_ms")
        private long durationMs;

        @SerializedName("preview_url")
        private String previewUrl;

        @SerializedName("track_number")
        private int trackNumber;

        @SerializedName("album")
        private SpotifyAlbumItem album;

        @SerializedName("artists")
        private List<SpotifyArtistItem> artists;

        public String getId() { return id; }
        public String getName() { return name; }
        public long getDurationMs() { return durationMs; }
        public String getPreviewUrl() { return previewUrl; }
        public int getTrackNumber() { return trackNumber; }
        public SpotifyAlbumItem getAlbum() { return album; }
        public List<SpotifyArtistItem> getArtists() { return artists; }

        public String getPrimaryArtistName() {
            if (artists != null && !artists.isEmpty()) {
                return artists.get(0).getName();
            }
            return "Unknown Artist";
        }

        public String getCoverUrl() {
            if (album != null) {
                return album.getCoverUrl();
            }
            return "";
        }
    }

    public static class SpotifyArtistItem {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        public String getId() { return id; }
        public String getName() { return name; }
    }

    public static class SpotifyImageItem {
        @SerializedName("url")
        private String url;

        @SerializedName("height")
        private int height;

        @SerializedName("width")
        private int width;

        public String getUrl() { return url; }
        public int getHeight() { return height; }
        public int getWidth() { return width; }
    }
}
