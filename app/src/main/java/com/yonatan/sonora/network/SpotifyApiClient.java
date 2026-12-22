package com.yonatan.sonora.network;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;

import com.yonatan.sonora.BuildConfig;
import com.yonatan.sonora.models.Album;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.Song;
import com.yonatan.sonora.models.Track;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Client for Spotify Web API (/v1/search, /v1/albums/{id}, /v1/albums/{id}/tracks, /v1/tracks/{id}).
 * Automatically handles Client Credentials flow using BuildConfig / local.properties secrets.
 */
public class SpotifyApiClient {

    private static final String TAG = "SpotifyApiClient";
    private static final String SPOTIFY_ACCOUNTS_BASE_URL = "https://accounts.spotify.com/";
    private static final String SPOTIFY_API_BASE_URL = "https://api.spotify.com/";

    private static SpotifyApiClient instance;

    private final SpotifyApiService authApiService;
    private final SpotifyApiService apiService;
    private final ExecutorService executor;
    private final Handler mainHandler;

    private String cachedAccessToken = "";
    private long tokenExpiryTimeMs = 0;

    public interface SpotifyCallback<T> {
        void onSuccess(T result);
        void onError(Exception e);
    }

    public static synchronized SpotifyApiClient getInstance() {
        if (instance == null) {
            instance = new SpotifyApiClient();
        }
        return instance;
    }

    private SpotifyApiClient() {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC);

        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit authRetrofit = new Retrofit.Builder()
                .baseUrl(SPOTIFY_ACCOUNTS_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        Retrofit apiRetrofit = new Retrofit.Builder()
                .baseUrl(SPOTIFY_API_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        this.authApiService = authRetrofit.create(SpotifyApiService.class);
        this.apiService = apiRetrofit.create(SpotifyApiService.class);
        this.executor = Executors.newFixedThreadPool(4);
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    private synchronized String getValidTokenSync() throws IOException {
        long now = System.currentTimeMillis();
        if (cachedAccessToken != null && !cachedAccessToken.isEmpty() && now < tokenExpiryTimeMs) {
            return "Bearer " + cachedAccessToken;
        }

        String clientId = BuildConfig.SPOTIFY_CLIENT_ID;
        String clientSecret = BuildConfig.SPOTIFY_CLIENT_SECRET;

        if (clientId == null || clientId.isEmpty() || clientSecret == null || clientSecret.isEmpty()) {
            throw new IOException("Spotify Client ID / Secret not configured in BuildConfig / local.properties");
        }

        String credentials = clientId + ":" + clientSecret;
        String basicAuth = "Basic " + Base64.encodeToString(credentials.getBytes(), Base64.NO_WRAP);

        Call<SpotifyTokenResponse> call = authApiService.getAccessToken(basicAuth, "client_credentials");
        Response<SpotifyTokenResponse> response = call.execute();

        if (response.isSuccessful() && response.body() != null) {
            SpotifyTokenResponse tokenResp = response.body();
            cachedAccessToken = tokenResp.getAccessToken();
            tokenExpiryTimeMs = now + (tokenResp.getExpiresIn() - 60) * 1000L;
            return "Bearer " + cachedAccessToken;
        } else {
            throw new IOException("Failed to obtain Spotify access token: " + response.code() + " " + response.message());
        }
    }

    public void searchCatalog(String query, String typeFilter, SpotifyCallback<List<MusicItem>> callback) {
        executor.execute(() -> {
            try {
                String token = getValidTokenSync();
                String spotifyType = "album,track";
                if ("album".equalsIgnoreCase(typeFilter)) spotifyType = "album";
                else if ("song".equalsIgnoreCase(typeFilter) || "track".equalsIgnoreCase(typeFilter)) spotifyType = "track";

                Call<SpotifySearchResponse> call = apiService.searchCatalog(token, query, spotifyType, 20);
                Response<SpotifySearchResponse> response = call.execute();

                List<MusicItem> results = new ArrayList<>();
                if (response.isSuccessful() && response.body() != null) {
                    SpotifySearchResponse body = response.body();

                    if (body.getAlbums() != null && body.getAlbums().getItems() != null) {
                        for (SpotifySearchResponse.SpotifyAlbumItem item : body.getAlbums().getItems()) {
                            int year = 2024;
                            try {
                                if (item.getReleaseDate() != null && item.getReleaseDate().length() >= 4) {
                                    year = Integer.parseInt(item.getReleaseDate().substring(0, 4));
                                }
                            } catch (Exception ignored) {}

                            Album album = new Album(
                                    item.getId(),
                                    item.getName(),
                                    item.getPrimaryArtistName(),
                                    item.getCoverUrl(),
                                    year,
                                    "Music",
                                    4.5,
                                    100,
                                    item.getTotalTracks(),
                                    "Spotify"
                            );
                            results.add(album);
                        }
                    }

                    if (body.getTracks() != null && body.getTracks().getItems() != null) {
                        for (SpotifySearchResponse.SpotifyTrackItem item : body.getTracks().getItems()) {
                            Track track = new Track(
                                    item.getId(),
                                    item.getName(),
                                    item.getPrimaryArtistName(),
                                    item.getCoverUrl(),
                                    2024,
                                    "Music",
                                    4.5,
                                    80,
                                    item.getTrackNumber(),
                                    (int) (item.getDurationMs() / 1000),
                                    item.getAlbum() != null ? item.getAlbum().getName() : "",
                                    item.getPreviewUrl() != null ? item.getPreviewUrl() : ""
                            );
                            results.add(track);
                        }
                    }
                }

                mainHandler.post(() -> callback.onSuccess(results));
            } catch (Exception e) {
                Log.e(TAG, "searchCatalog error", e);
                mainHandler.post(() -> callback.onError(e));
            }
        });
    }

    public void getAlbumTracks(String albumId, SpotifyCallback<List<Song>> callback) {
        executor.execute(() -> {
            try {
                String token = getValidTokenSync();
                Call<SpotifySearchResponse.TrackContainer> call = apiService.getAlbumTracks(token, albumId);
                Response<SpotifySearchResponse.TrackContainer> response = call.execute();

                List<Song> tracks = new ArrayList<>();
                if (response.isSuccessful() && response.body() != null && response.body().getItems() != null) {
                    for (SpotifySearchResponse.SpotifyTrackItem item : response.body().getItems()) {
                        Track t = new Track(
                                item.getId(),
                                item.getName(),
                                item.getPrimaryArtistName(),
                                item.getCoverUrl(),
                                2024,
                                "Music",
                                4.5,
                                50,
                                item.getTrackNumber(),
                                (int) (item.getDurationMs() / 1000),
                                "",
                                item.getPreviewUrl() != null ? item.getPreviewUrl() : ""
                        );
                        tracks.add(t);
                    }
                }
                mainHandler.post(() -> callback.onSuccess(tracks));
            } catch (Exception e) {
                Log.e(TAG, "getAlbumTracks error", e);
                mainHandler.post(() -> callback.onError(e));
            }
        });
    }
}
