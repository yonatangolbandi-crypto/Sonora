package com.yonatan.sonora.models;

import java.io.Serializable;

/**
 * Model representing an item in the "Popular with Friends" carousel:
 * contains the music item (album) along with the friend's avatar, rating, and user info.
 */
public class PopularFriendItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private MusicItem musicItem;
    private String friendUserId;
    private String friendUsername;
    private String friendAvatarUrl;
    private double rating;
    private String reviewId;
    private String reviewText;
    private int coverResId = 0;
    private int avatarResId = 0;

    public PopularFriendItem() {
    }

    public PopularFriendItem(MusicItem musicItem, String friendUserId, String friendUsername,
                             String friendAvatarUrl, double rating, String reviewId, String reviewText) {
        this.musicItem = musicItem;
        this.friendUserId = friendUserId;
        this.friendUsername = friendUsername;
        this.friendAvatarUrl = friendAvatarUrl;
        this.rating = rating;
        this.reviewId = reviewId;
        this.reviewText = reviewText;
    }

    public PopularFriendItem(MusicItem musicItem, String friendUserId, String friendUsername,
                             String friendAvatarUrl, double rating, String reviewId, String reviewText,
                             int coverResId, int avatarResId) {
        this.musicItem = musicItem;
        this.friendUserId = friendUserId;
        this.friendUsername = friendUsername;
        this.friendAvatarUrl = friendAvatarUrl;
        this.rating = rating;
        this.reviewId = reviewId;
        this.reviewText = reviewText;
        this.coverResId = coverResId;
        this.avatarResId = avatarResId;
    }

    public int getCoverResId() {
        return coverResId;
    }

    public void setCoverResId(int coverResId) {
        this.coverResId = coverResId;
    }

    public int getAvatarResId() {
        return avatarResId;
    }

    public void setAvatarResId(int avatarResId) {
        this.avatarResId = avatarResId;
    }

    public MusicItem getMusicItem() {
        return musicItem;
    }

    public void setMusicItem(MusicItem musicItem) {
        this.musicItem = musicItem;
    }

    public String getFriendUserId() {
        return friendUserId;
    }

    public void setFriendUserId(String friendUserId) {
        this.friendUserId = friendUserId;
    }

    public String getFriendUsername() {
        return friendUsername;
    }

    public void setFriendUsername(String friendUsername) {
        this.friendUsername = friendUsername;
    }

    public String getFriendAvatarUrl() {
        return friendAvatarUrl;
    }

    public void setFriendAvatarUrl(String friendAvatarUrl) {
        this.friendAvatarUrl = friendAvatarUrl;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public String getCoverUrl() {
        return musicItem != null ? musicItem.getCoverUrl() : "";
    }

    public String getTitle() {
        return musicItem != null ? musicItem.getTitle() : "";
    }

    public String getArtist() {
        return musicItem != null ? musicItem.getArtist() : "";
    }
}
