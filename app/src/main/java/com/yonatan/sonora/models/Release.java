package com.yonatan.sonora.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * מחלקה המייצגת הוצאת מוזיקה (Release: Album, EP, Single or Track) ב-SONORA.
 * יורשת מ-{@link MusicItem} ומממשת עקרונות OOP (כימוס, הפשטה וירושה) עבור דיאגרמת מחלקות UML.
 *
 * OOP Model representing a Music Release (Album / EP / Single / Track).
 */
public class Release extends MusicItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String releaseType; // "album", "ep", "single", "track"
    private int trackCount;
    private int durationSeconds;
    private String recordLabel;
    private List<Song> tracklist;

    public Release() {
        super();
        this.releaseType = "album";
        this.trackCount = 0;
        this.durationSeconds = 0;
        this.recordLabel = "";
        this.tracklist = new ArrayList<>();
    }

    public Release(String id, String title, String artist, String coverUrl,
                   String releaseType, int releaseYear, String genre,
                   double averageRating, int ratingsCount, int trackCount,
                   int durationSeconds, String recordLabel) {
        super(id, title, artist, coverUrl, releaseType, releaseYear, genre, averageRating, ratingsCount);
        this.releaseType = releaseType;
        this.trackCount = trackCount;
        this.durationSeconds = durationSeconds;
        this.recordLabel = recordLabel;
        this.tracklist = new ArrayList<>();
    }

    public String getReleaseType() {
        return (releaseType == null || releaseType.isEmpty()) ? getItemType() : releaseType;
    }

    public void setReleaseType(String releaseType) {
        this.releaseType = releaseType;
        setItemType(releaseType);
    }

    public int getTrackCount() {
        if (trackCount > 0) return trackCount;
        return (tracklist != null) ? tracklist.size() : 0;
    }

    public void setTrackCount(int trackCount) {
        this.trackCount = trackCount;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public String getRecordLabel() {
        return recordLabel;
    }

    public void setRecordLabel(String recordLabel) {
        this.recordLabel = recordLabel;
    }

    public List<Song> getTracklist() {
        if (tracklist == null) {
            tracklist = new ArrayList<>();
        }
        return tracklist;
    }

    public void setTracklist(List<Song> tracklist) {
        this.tracklist = tracklist;
        if (tracklist != null && this.trackCount == 0) {
            this.trackCount = tracklist.size();
        }
    }

    public void addTrack(Song song) {
        if (this.tracklist == null) {
            this.tracklist = new ArrayList<>();
        }
        this.tracklist.add(song);
        this.trackCount = this.tracklist.size();
    }

    public String getFormattedDuration() {
        if (durationSeconds <= 0) return "";
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        if (minutes >= 60) {
            int hours = minutes / 60;
            int remMins = minutes % 60;
            return String.format(Locale.US, "%d שעות %d דקות", hours, remMins);
        }
        return String.format(Locale.US, "%d דקות %02d שניות", minutes, seconds);
    }

    @Override
    public String getDetailedSubtitle() {
        StringBuilder sb = new StringBuilder();
        String typeDisplay = "album".equalsIgnoreCase(getReleaseType()) ? "אלבום" :
                ("ep".equalsIgnoreCase(getReleaseType()) ? "EP" : "סינגל / רצועה");
        sb.append(typeDisplay);

        if (releaseYear > 0) {
            sb.append(" • ").append(releaseYear);
        }
        if (getTrackCount() > 0) {
            sb.append(" • ").append(getTrackCount()).append(" רצועות");
        }
        if (durationSeconds > 0) {
            sb.append(" • ").append(getFormattedDuration());
        }
        if (genre != null && !genre.isEmpty()) {
            sb.append(" • ").append(genre);
        }
        return sb.toString();
    }
}
