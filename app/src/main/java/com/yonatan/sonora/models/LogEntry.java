package com.yonatan.sonora.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * מחלקה המייצגת רשומת תיעוד האזנה ודירוג (Log & Rate Entry) ב-SONORA.
 * כוללת דירוג כוכבים (כולל חצאי כוכבים), תגי מצב רוח/הקשר (Mood/Context Tags),
 * טקסט ביקורת, האם מדובר בהאזנה חוזרת (Re-listen), ונתונים חברתיים.
 *
 * OOP Model representing a Music Log & Rating Entry.
 */
public class LogEntry implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String userId;
    private String username;
    private String userAvatar;
    private String musicItemId;
    private String musicItemType;
    private String itemTitle;
    private String itemArtist;
    private String itemCover;
    private double rating; // 0.5 to 5.0 (supports half stars!)
    private String reviewText;
    private List<String> moodTags;
    private boolean isReListen;
    private long timestamp;
    private int likesCount;
    private int commentsCount;
    private boolean isLiked;

    public LogEntry() {
        this.id = "";
        this.userId = "";
        this.username = "";
        this.userAvatar = "";
        this.musicItemId = "";
        this.musicItemType = "album";
        this.itemTitle = "";
        this.itemArtist = "";
        this.itemCover = "";
        this.rating = 5.0;
        this.reviewText = "";
        this.moodTags = new ArrayList<>();
        this.isReListen = false;
        this.timestamp = System.currentTimeMillis();
        this.likesCount = 0;
        this.commentsCount = 0;
        this.isLiked = false;
    }

    public LogEntry(String id, String userId, String username, String userAvatar,
                    String musicItemId, String musicItemType, String itemTitle,
                    String itemArtist, String itemCover, double rating,
                    String reviewText, List<String> moodTags, boolean isReListen,
                    long timestamp) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.userAvatar = userAvatar;
        this.musicItemId = musicItemId;
        this.musicItemType = musicItemType;
        this.itemTitle = itemTitle;
        this.itemArtist = itemArtist;
        this.itemCover = itemCover;
        this.rating = rating;
        this.reviewText = reviewText;
        this.moodTags = (moodTags != null) ? moodTags : new ArrayList<>();
        this.isReListen = isReListen;
        this.timestamp = timestamp;
        this.likesCount = 0;
        this.commentsCount = 0;
        this.isLiked = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getMusicItemId() {
        return musicItemId;
    }

    public void setMusicItemId(String musicItemId) {
        this.musicItemId = musicItemId;
    }

    public String getMusicItemType() {
        return musicItemType;
    }

    public void setMusicItemType(String musicItemType) {
        this.musicItemType = musicItemType;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public void setItemTitle(String itemTitle) {
        this.itemTitle = itemTitle;
    }

    public String getItemArtist() {
        return itemArtist;
    }

    public void setItemArtist(String itemArtist) {
        this.itemArtist = itemArtist;
    }

    public String getItemCover() {
        return itemCover;
    }

    public void setItemCover(String itemCover) {
        this.itemCover = itemCover;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public List<String> getMoodTags() {
        if (moodTags == null) moodTags = new ArrayList<>();
        return moodTags;
    }

    public void setMoodTags(List<String> moodTags) {
        this.moodTags = moodTags;
    }

    public void addMoodTag(String tag) {
        if (this.moodTags == null) this.moodTags = new ArrayList<>();
        if (!this.moodTags.contains(tag)) {
            this.moodTags.add(tag);
        }
    }

    public boolean isReListen() {
        return isReListen;
    }

    public void setReListen(boolean reListen) {
        isReListen = reListen;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(int likesCount) {
        this.likesCount = likesCount;
    }

    public int getCommentsCount() {
        return commentsCount;
    }

    public void setCommentsCount(int commentsCount) {
        this.commentsCount = commentsCount;
    }

    public boolean isLiked() {
        return isLiked;
    }

    public void setLiked(boolean liked) {
        isLiked = liked;
    }

    /**
     * המרת רשומת יומן לאובייקט הביקורת של המערכת (תאימות רחורנית)
     */
    public Review toReview() {
        Review r = new Review(id, userId, username, userAvatar, musicItemId, musicItemType,
                itemTitle, itemArtist, itemCover, rating, reviewText, timestamp);
        r.setLikesCount(likesCount);
        r.setCommentsCount(commentsCount);
        r.setLiked(isLiked);
        return r;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LogEntry)) return false;
        LogEntry logEntry = (LogEntry) o;
        return Objects.equals(id, logEntry.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
