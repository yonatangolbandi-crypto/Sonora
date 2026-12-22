package com.yonatan.sonora.data;

import com.yonatan.sonora.models.LogEntry;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Song;
import com.yonatan.sonora.models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * מכלול נתוני דוגמה (In-Memory Mock Data Source & Repository) עבור SONORA.
 * מספק נתונים עשירים וריאליסטיים עבור אלבומים, EPs, שירים, רשימת רצועות (Tracklist),
 * ביקורות חברים, דירוגים כולל חצאי כוכבים (0.5 - 5.0) ותגי מצב רוח/הקשר.
 *
 * In-Memory Mock Repository providing realistic releases, tracklists, friend logs and mood tags.
 */
public class MockRepository {

    private static MockRepository instance;

    private final List<Release> sampleReleases = new ArrayList<>();
    private final List<LogEntry> sampleLogs = new ArrayList<>();
    private final List<User> sampleUsers = new ArrayList<>();

    public static synchronized MockRepository getInstance() {
        if (instance == null) {
            instance = new MockRepository();
        }
        return instance;
    }

    private MockRepository() {
        initSampleData();
    }

    private void initSampleData() {
        // 1. משתמשי דוגמה
        User user1 = new User("user_maya", "Maya_Music", "maya@example.com", "hash", "מאיה כהן", "חופרת על אלבומים משנות ה-70 וה-90 🎧", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=300");
        user1.setFollowersCount(142);
        user1.setFollowingCount(89);
        user1.setLoggedCount(312);
        user1.setReviewsCount(94);

        User user2 = new User("user_dan", "Dan_Groove", "dan@example.com", "hash", "דן לוי", "אספן וינילים, חובב רוק מתקדם ופולק", "https://images.unsplash.com/photo-1570295999919-56ceb5ecca61?w=300");
        user2.setFollowersCount(98);
        user2.setFollowingCount(110);
        user2.setLoggedCount(245);
        user2.setReviewsCount(68);

        User user3 = new User("user_noa", "Noa_Melody", "noa@example.com", "hash", "נועה רוזן", "אינדי, אמביאנט ומה שביניהם ✨", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=300");
        user3.setFollowersCount(210);
        user3.setFollowingCount(150);
        user3.setLoggedCount(420);
        user3.setReviewsCount(130);

        sampleUsers.add(user1);
        sampleUsers.add(user2);
        sampleUsers.add(user3);

        // 2. אלבומים ו-EPs מפורסמים עם Tracklists מלאים
        Release r1 = new Release("album_darkside", "The Dark Side of the Moon", "Pink Floyd",
                "https://upload.wikimedia.org/wikipedia/en/3/3b/Dark_Side_of_the_Moon.png",
                "album", 1973, "Progressive Rock", 4.9, 1540, 10, 2580, "Harvest / Capitol");
        r1.setPreviewUrl("https://audio-ssl.itunes.apple.com/itunes-assets/AudioVideo126/v4/91/36/53/91365319-a29d-b8d9-399a-32f22b7a0d1d/mzaf_16388485292415174365.plus.aac.p.m4a");
        r1.addTrack(new Song("s1", "Speak to Me / Breathe", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.8, 120, 1, 238, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s2", "On the Run", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.5, 95, 2, 215, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s3", "Time", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 5.0, 450, 3, 413, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s4", "The Great Gig in the Sky", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.9, 310, 4, 284, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s5", "Money", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.8, 390, 5, 382, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s6", "Us and Them", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.9, 280, 6, 462, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s7", "Any Colour You Like", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.6, 110, 7, 205, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s8", "Brain Damage", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.8, 200, 8, 226, "The Dark Side of the Moon", r1.getPreviewUrl()));
        r1.addTrack(new Song("s9", "Eclipse", "Pink Floyd", r1.getCoverUrl(), 1973, "Progressive Rock", 4.9, 240, 9, 123, "The Dark Side of the Moon", r1.getPreviewUrl()));

        Release r2 = new Release("album_tpab", "To Pimp a Butterfly", "Kendrick Lamar",
                "https://upload.wikimedia.org/wikipedia/en/f/f6/Kendrick_Lamar_-_To_Pimp_a_Butterfly.png",
                "album", 2015, "Conscious Hip-Hop / Jazz Rap", 4.8, 1290, 16, 4730, "Top Dawg / Interscope");
        r2.setPreviewUrl("https://audio-ssl.itunes.apple.com/itunes-assets/AudioVideo122/v4/bf/16/bb/bf16bb65-0210-92a0-4fdf-45a7d65b7580/mzaf_13506440268804245995.plus.aac.p.m4a");
        r2.addTrack(new Song("tp1", "Wesley's Theory", "Kendrick Lamar", r2.getCoverUrl(), 2015, "Hip-Hop", 4.9, 210, 1, 287, "To Pimp a Butterfly", r2.getPreviewUrl()));
        r2.addTrack(new Song("tp2", "King Kunta", "Kendrick Lamar", r2.getCoverUrl(), 2015, "Hip-Hop", 4.8, 480, 2, 234, "To Pimp a Butterfly", r2.getPreviewUrl()));
        r2.addTrack(new Song("tp3", "Alright", "Kendrick Lamar", r2.getCoverUrl(), 2015, "Hip-Hop", 5.0, 600, 3, 219, "To Pimp a Butterfly", r2.getPreviewUrl()));
        r2.addTrack(new Song("tp4", "These Walls", "Kendrick Lamar", r2.getCoverUrl(), 2015, "Hip-Hop", 4.7, 180, 4, 300, "To Pimp a Butterfly", r2.getPreviewUrl()));
        r2.addTrack(new Song("tp5", "How Much a Dollar Cost", "Kendrick Lamar", r2.getCoverUrl(), 2015, "Hip-Hop", 4.9, 320, 5, 261, "To Pimp a Butterfly", r2.getPreviewUrl()));

        Release r3 = new Release("album_okcomputer", "OK Computer", "Radiohead",
                "https://upload.wikimedia.org/wikipedia/en/a/a1/Radiohead.okcomputer.albumart.jpg",
                "album", 1997, "Alternative Rock", 4.9, 1420, 12, 3200, "Parlophone");
        r3.setPreviewUrl("https://audio-ssl.itunes.apple.com/itunes-assets/AudioVideo122/v4/05/23/e8/0523e802-f38b-0803-fb91-b3ed997ecb1e/mzaf_849642646274474773.plus.aac.p.m4a");
        r3.addTrack(new Song("ok1", "Airbag", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 4.8, 190, 1, 284, "OK Computer", r3.getPreviewUrl()));
        r3.addTrack(new Song("ok2", "Paranoid Android", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 5.0, 750, 2, 383, "OK Computer", r3.getPreviewUrl()));
        r3.addTrack(new Song("ok3", "Subterranean Homesick Alien", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 4.6, 140, 3, 267, "OK Computer", r3.getPreviewUrl()));
        r3.addTrack(new Song("ok4", "Exit Music (For a Film)", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 4.9, 520, 4, 264, "OK Computer", r3.getPreviewUrl()));
        r3.addTrack(new Song("ok5", "Karma Police", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 4.9, 680, 5, 264, "OK Computer", r3.getPreviewUrl()));
        r3.addTrack(new Song("ok6", "No Surprises", "Radiohead", r3.getCoverUrl(), 1997, "Alt Rock", 4.9, 610, 6, 228, "OK Computer", r3.getPreviewUrl()));

        Release r4 = new Release("ep_boygenius", "the record", "boygenius",
                "https://upload.wikimedia.org/wikipedia/en/d/d5/Boygenius_-_The_Record.png",
                "ep", 2023, "Indie Rock / Folk", 4.6, 880, 6, 1260, "Interscope");
        r4.setPreviewUrl("https://audio-ssl.itunes.apple.com/itunes-assets/AudioVideo116/v4/58/01/5e/58015e10-9118-28dd-a8df-7554b5dfd4f0/mzaf_13328229712079010077.plus.aac.p.m4a");
        r4.addTrack(new Song("bg1", "Without You Without Them", "boygenius", r4.getCoverUrl(), 2023, "Indie Folk", 4.4, 80, 1, 81, "the record", r4.getPreviewUrl()));
        r4.addTrack(new Song("bg2", "$20", "boygenius", r4.getCoverUrl(), 2023, "Indie Rock", 4.8, 310, 2, 200, "the record", r4.getPreviewUrl()));
        r4.addTrack(new Song("bg3", "Emily I'm Sorry", "boygenius", r4.getCoverUrl(), 2023, "Indie Folk", 4.7, 240, 3, 214, "the record", r4.getPreviewUrl()));
        r4.addTrack(new Song("bg4", "Not Strong Enough", "boygenius", r4.getCoverUrl(), 2023, "Indie Rock", 4.9, 530, 4, 234, "the record", r4.getPreviewUrl()));

        Release r5 = new Release("album_blonde", "Blonde", "Frank Ocean",
                "https://upload.wikimedia.org/wikipedia/en/a/a0/Blonde_-_Frank_Ocean.jpeg",
                "album", 2016, "R&B / Neo-Soul", 4.9, 1680, 17, 3600, "Boys Don't Cry");
        r5.setPreviewUrl("https://audio-ssl.itunes.apple.com/itunes-assets/AudioVideo112/v4/c4/ef/07/c4ef0728-6622-3a9d-b4f0-bc37aa31f13a/mzaf_13493722572242168393.plus.aac.p.m4a");
        r5.addTrack(new Song("b1", "Nikes", "Frank Ocean", r5.getCoverUrl(), 2016, "R&B", 4.7, 410, 1, 314, "Blonde", r5.getPreviewUrl()));
        r5.addTrack(new Song("b2", "Ivy", "Frank Ocean", r5.getCoverUrl(), 2016, "R&B", 4.9, 650, 2, 249, "Blonde", r5.getPreviewUrl()));
        r5.addTrack(new Song("b3", "Pink + White", "Frank Ocean", r5.getCoverUrl(), 2016, "R&B", 5.0, 890, 3, 184, "Blonde", r5.getPreviewUrl()));
        r5.addTrack(new Song("b4", "Nights", "Frank Ocean", r5.getCoverUrl(), 2016, "R&B", 5.0, 990, 4, 307, "Blonde", r5.getPreviewUrl()));
        r5.addTrack(new Song("b5", "White Ferrari", "Frank Ocean", r5.getCoverUrl(), 2016, "R&B", 4.9, 710, 5, 248, "Blonde", r5.getPreviewUrl()));

        sampleReleases.add(r1);
        sampleReleases.add(r2);
        sampleReleases.add(r3);
        sampleReleases.add(r4);
        sampleReleases.add(r5);

        // 3. תיעודי האזנות וביקורות של חברים (Friends' Music Logs with half-stars & mood tags)
        long now = System.currentTimeMillis();
        long hour = 3600 * 1000L;

        LogEntry l1 = new LogEntry(
                UUID.randomUUID().toString(),
                user1.getId(), user1.getUsername(), user1.getAvatarUrl(),
                r1.getId(), r1.getItemType(), r1.getTitle(), r1.getArtist(), r1.getCoverUrl(),
                4.5, "האזנה מופתית בשעת לילה מאוחרת עם אוזניות. מעברי הסאונד ב-Time ו-Money פשוט על-זמניים! 🌌",
                Arrays.asList("#LateNight", "#Vinyl", "#Masterpiece"), true, now - (2 * hour)
        );
        l1.setLikesCount(24);
        l1.setCommentsCount(5);
        l1.setLiked(true);

        LogEntry l2 = new LogEntry(
                UUID.randomUUID().toString(),
                user2.getId(), user2.getUsername(), user2.getAvatarUrl(),
                r3.getId(), r3.getItemType(), r3.getTitle(), r3.getArtist(), r3.getCoverUrl(),
                5.0, "אחת היצירות החשובות ביותר בתולדות הרוק האלטרנטיבי. Paranoid Android הוא המנון של דור completo.",
                Arrays.asList("#Chill", "#Masterpiece", "#AltRock"), false, now - (5 * hour)
        );
        l2.setLikesCount(18);
        l2.setCommentsCount(3);

        LogEntry l3 = new LogEntry(
                UUID.randomUUID().toString(),
                user3.getId(), user3.getUsername(), user3.getAvatarUrl(),
                r5.getId(), r5.getItemType(), r5.getTitle(), r5.getArtist(), r5.getCoverUrl(),
                4.5, "Nights פשוט מעביר צמרמורת בכל פעם מחדש במעבר בין החלק הראשון לשני. אלבום לכל מצב רוח.",
                Arrays.asList("#RainyDay", "#Focus", "#Melancholy"), true, now - (12 * hour)
        );
        l3.setLikesCount(32);
        l3.setCommentsCount(7);

        LogEntry l4 = new LogEntry(
                UUID.randomUUID().toString(),
                user1.getId(), user1.getUsername(), user1.getAvatarUrl(),
                r4.getId(), r4.getItemType(), r4.getTitle(), r4.getArtist(), r4.getCoverUrl(),
                4.0, "EP עוצמתי בטירוף! ההרמוניות הקוליות של בויג'יניוס יוצרות עומק רגשי נדיר.",
                Arrays.asList("#IndieFolk", "#LateNight"), false, now - (24 * hour)
        );
        l4.setLikesCount(15);
        l4.setCommentsCount(2);

        sampleLogs.add(l1);
        sampleLogs.add(l2);
        sampleLogs.add(l3);
        sampleLogs.add(l4);
    }

    public List<Release> getAllReleases() {
        return Collections.unmodifiableList(sampleReleases);
    }

    public Release getReleaseById(String id) {
        for (Release r : sampleReleases) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }

    public List<LogEntry> getAllLogs() {
        return Collections.unmodifiableList(sampleLogs);
    }

    public void addLogEntry(LogEntry log) {
        sampleLogs.add(0, log);
    }

    public List<User> getSampleUsers() {
        return Collections.unmodifiableList(sampleUsers);
    }
}
