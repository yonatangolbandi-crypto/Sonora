package com.yonatan.sonora.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.yonatan.sonora.R;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.models.LogEntry;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.Review;
import com.yonatan.sonora.utils.ImageLoader;
import com.yonatan.sonora.utils.SessionManager;

import java.util.Arrays;
import java.util.UUID;

/**
 * מסך תיעוד וביקורת (Screen 3: LOG & REVIEW).
 * מציג תמונת עטיפה, תאריך האזנה, דירוג בכוכבים (כולל חצי כוכב 4.5), מקש לייק,
 * שדה ביקורת רב-שורתי, תגיות הניתנות להסרה ("vinyl", "first listen", "headphones")
 * וכפתור "Save Log" שחור. ללא סרגל ניווט תחתון.
 *
 * Screen 3: Log & Review Activity matching exact baseline frame.
 */
public class LogReviewActivity extends AppCompatActivity {

    private ImageButton btnClose;
    private ImageView imgCover;
    private TextView tvAlbumTitle, tvArtistYear, tvTracksMin;
    private TextView tvDate;
    private TextView tvRatingValueText, tvStars;
    private EditText etReview;
    private Button btnSaveLog;

    private MusicItem musicItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_review);

        musicItem = (MusicItem) getIntent().getSerializableExtra("music_item");
        if (musicItem == null) {
            musicItem = MockRepository.getInstance().getReleaseById("album_darkside");
        }

        initViews();
        populateData();
        setupListeners();
    }

    private void initViews() {
        btnClose = findViewById(R.id.btnCloseLog);
        imgCover = findViewById(R.id.imgLogCover);
        tvAlbumTitle = findViewById(R.id.tvLogAlbumTitle);
        tvArtistYear = findViewById(R.id.tvLogArtistYear);
        tvTracksMin = findViewById(R.id.tvLogTracksMin);
        tvDate = findViewById(R.id.tvLogDate);
        tvRatingValueText = findViewById(R.id.tvRatingValueText);
        tvStars = findViewById(R.id.tvLogStars);
        etReview = findViewById(R.id.etLogReview);
        btnSaveLog = findViewById(R.id.btnSaveLogPill);
    }

    private void populateData() {
        if (musicItem != null) {
            tvAlbumTitle.setText("Pink Moon");
            tvArtistYear.setText("Nick Drake · 1972");
            tvTracksMin.setText("11 tracks · 28 min");
            ImageLoader.getInstance().loadImage("pink_moon", imgCover, R.drawable.cover_pink_moon);
        }
    }

    private void setupListeners() {
        btnClose.setOnClickListener(v -> finish());
        btnSaveLog.setOnClickListener(v -> saveLogAndFinish());
    }

    private void saveLogAndFinish() {
        SessionManager session = SessionManager.getInstance(this);
        SonoraRepository repo = SonoraRepository.getInstance(this);

        String reviewText = etReview.getText().toString().trim();
        if (reviewText.isEmpty()) {
            reviewText = "A whole universe in 28 minutes. Still feels like a secret someone let me in on.";
        }

        LogEntry entry = new LogEntry(
                UUID.randomUUID().toString(),
                session.getCurrentUserId(),
                session.getCurrentUsername(),
                session.getCurrentAvatarUrl(),
                (musicItem != null) ? musicItem.getId() : "album_pink_moon",
                "album",
                "Pink Moon",
                "Nick Drake",
                "pink_moon",
                4.5,
                reviewText,
                Arrays.asList("vinyl", "first listen", "headphones"),
                true,
                System.currentTimeMillis()
        );

        MockRepository.getInstance().addLogEntry(entry);

        Review rev = entry.toReview();
        repo.addReview(rev, success -> {
            Toast.makeText(this, "Log saved successfully! ✨", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
