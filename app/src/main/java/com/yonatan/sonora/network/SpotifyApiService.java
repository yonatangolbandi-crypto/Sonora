package com.yonatan.sonora.network;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * Retrofit Interface defining Spotify Web API endpoints:
 * - /api/token (OAuth Client Credentials Token Provider)
 * - /v1/search (Search albums, tracks, artists)
 * - /v1/albums/{id} (Get album details)
 * - /v1/albums/{id}/tracks (Get album tracks)
 * - /v1/tracks/{id} (Get track details)
 */
public interface SpotifyApiService {

    @FormUrlEncoded
    @POST("api/token")
    Call<SpotifyTokenResponse> getAccessToken(
            @Header("Authorization") String basicAuth,
            @Field("grant_type") String grantType
    );

    @GET("v1/search")
    Call<SpotifySearchResponse> searchCatalog(
            @Header("Authorization") String bearerToken,
            @Query("q") String query,
            @Query("type") String type,
            @Query("limit") int limit
    );

    @GET("v1/albums/{id}")
    Call<SpotifySearchResponse.SpotifyAlbumItem> getAlbum(
            @Header("Authorization") String bearerToken,
            @Path("id") String albumId
    );

    @GET("v1/albums/{id}/tracks")
    Call<SpotifySearchResponse.TrackContainer> getAlbumTracks(
            @Header("Authorization") String bearerToken,
            @Path("id") String albumId
    );

    @GET("v1/tracks/{id}")
    Call<SpotifySearchResponse.SpotifyTrackItem> getTrack(
            @Header("Authorization") String bearerToken,
            @Path("id") String trackId
    );
}
