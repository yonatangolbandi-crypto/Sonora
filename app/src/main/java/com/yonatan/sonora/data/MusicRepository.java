package com.yonatan.sonora.data;

import android.content.Context;

import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.models.LogEntry;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Review;
import com.yonatan.sonora.models.Song;
import com.yonatan.sonora.network.SpotifyApiClient;

import java.util.ArrayList;
import java.util.List;

/**
 * שכבת Data Repository המרכזית (MusicRepository).
 * מנהלת שילוב בין שאילתות בזמן אמת מול Spotify Web API לבין נתוני ברירת המחדל (Fixtures)
 * ומטמון מקומי ב-SQLite ו-In-Memory, כך שהאפליקציה פועלת באופן חלק במצב לא מקוון,
 * ללא אימות, או בעת מגבלת Rate Limit.
 *
 * Repository merging live Spotify Web API responses with local fixtures and SQLite database.
 */
public class MusicRepository {

    private static MusicRepository instance;

    private final MockRepository mockRepo;
    private final SonoraRepository dbRepo;
    private final SpotifyApiClient spotifyClient;

    public interface RepositoryCallback<T> {
        void onComplete(T result);
    }

    public static synchronized MusicRepository getInstance(Context context) {
        if (instance == null) {
            instance = new MusicRepository(context.getApplicationContext());
        }
        return instance;
    }

    private MusicRepository(Context context) {
        this.mockRepo = MockRepository.getInstance();
        this.dbRepo = SonoraRepository.getInstance(context);
        this.spotifyClient = SpotifyApiClient.getInstance();
    }

    public List<Release> getDefaultReleases() {
        return mockRepo.getAllReleases();
    }

    public Release getReleaseById(String id) {
        Release release = mockRepo.getReleaseById(id);
        if (release == null && "album_pink_moon".equalsIgnoreCase(id)) {
            release = mockRepo.getReleaseById("album_darkside");
        }
        return release;
    }

    public List<LogEntry> getAllLogs() {
        return mockRepo.getAllLogs();
    }

    public void addLogEntry(LogEntry entry, RepositoryCallback<Boolean> callback) {
        mockRepo.addLogEntry(entry);
        Review rev = entry.toReview();
        dbRepo.addReview(rev, success -> {
            if (callback != null) callback.onComplete(success);
        });
    }

    public void searchCatalog(String query, String typeFilter, RepositoryCallback<List<MusicItem>> callback) {
        if (query == null || query.trim().isEmpty()) {
            List<MusicItem> defaults = new ArrayList<>(mockRepo.getAllReleases());
            callback.onComplete(defaults);
            return;
        }

        spotifyClient.searchCatalog(query, typeFilter, new SpotifyApiClient.SpotifyCallback<List<MusicItem>>() {
            @Override
            public void onSuccess(List<MusicItem> result) {
                if (result != null && !result.isEmpty()) {
                    callback.onComplete(result);
                } else {
                    dbRepo.searchLocalMusic(query, typeFilter, callback::onComplete);
                }
            }

            @Override
            public void onError(Exception e) {
                dbRepo.searchLocalMusic(query, typeFilter, callback::onComplete);
            }
        });
    }

    public void getAlbumTracks(String albumId, RepositoryCallback<List<Song>> callback) {
        Release local = mockRepo.getReleaseById(albumId);
        if (local != null && local.getTracklist() != null && !local.getTracklist().isEmpty()) {
            callback.onComplete(local.getTracklist());
            return;
        }

        spotifyClient.getAlbumTracks(albumId, new SpotifyApiClient.SpotifyCallback<List<Song>>() {
            @Override
            public void onSuccess(List<Song> result) {
                callback.onComplete(result);
            }

            @Override
            public void onError(Exception e) {
                if (local != null) {
                    callback.onComplete(local.getTracklist());
                } else {
                    callback.onComplete(new ArrayList<>());
                }
            }
        });
    }
}
