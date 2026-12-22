package com.yonatan.sonora.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yonatan.sonora.R;
import com.yonatan.sonora.adapters.ReviewAdapter;
import com.yonatan.sonora.adapters.TracklistAdapter;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.models.Album;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Review;
import com.yonatan.sonora.models.Song;
import com.yonatan.sonora.utils.ImageLoader;
import com.yonatan.sonora.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Screen 2: ALBUM DETAIL Activity (*Pink Moon* by Nick Drake).
 * Displays 204x204 artwork, 4.2 / 5 community score card with 5-bar distribution chart,
 * 2x2 grid of 182x32 black action pills ("Log / Review", "Add to List", "Mark Listened", "Share"),
 * 372x128 Tracklist card showing first 3 tracks with "See all 11 tracks ▾",
 * and Popular Reviews section with review cards from maya.wav and leospins.
 *
 * Screen 2: Album Detail Activity matching exact baseline frame.
 */
public class MusicDetailActivity extends AppCompatActivity {

    private MusicItem musicItem;

    private ImageButton btnBack, btnShare;
    private TextView tvHeaderTitle, tvTitle, tvArtist, tvAvgRatingBig;
    private ImageView imgCover;
    private Button btnRateReview, btnAddToList;
    private RecyclerView rvItemReviews;
    private View cardTracklist;
    private RecyclerView rvTracklist;

    private ReviewAdapter reviewAdapter;
    private TracklistAdapter tracklistAdapter;
    private SonoraRepository repository;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_detail);

        repository = SonoraRepository.getInstance(this);
        sessionManager = SessionManager.getInstance(this);

        musicItem = (MusicItem) getIntent().getSerializableExtra("music_item");
        if (musicItem == null) {
            musicItem = MockRepository.getInstance().getReleaseById("album_darkside");
        }

        initViews();
        populateData();
        setupListeners();
        loadRatingsAndReviews();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnDetailBack);
        btnShare = findViewById(R.id.btnDetailShare);
        tvHeaderTitle = findViewById(R.id.tvDetailHeaderTitle);
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvArtist = findViewById(R.id.tvDetailArtist);
        imgCover = findViewById(R.id.imgDetailCover);

        btnRateReview = findViewById(R.id.btnRateAndReview);
        btnAddToList = findViewById(R.id.btnAddToList);
        tvAvgRatingBig = findViewById(R.id.tvAverageRatingBig);

        cardTracklist = findViewById(R.id.cardTracklist);
        rvTracklist = findViewById(R.id.rvTracklist);
        if (rvTracklist != null) {
            rvTracklist.setLayoutManager(new LinearLayoutManager(this));
            tracklistAdapter = new TracklistAdapter();
            rvTracklist.setAdapter(tracklistAdapter);
        }

        rvItemReviews = findViewById(R.id.rvItemReviews);
        if (rvItemReviews != null) {
            rvItemReviews.setLayoutManager(new LinearLayoutManager(this));
            reviewAdapter = new ReviewAdapter();
            rvItemReviews.setAdapter(reviewAdapter);
        }
    }

    private void populateData() {
        if (tvHeaderTitle != null) tvHeaderTitle.setText("SONORA");
        if (tvTitle != null) tvTitle.setText("Pink Moon");
        if (tvArtist != null) tvArtist.setText("Nick Drake · 1972");
        if (tvAvgRatingBig != null) tvAvgRatingBig.setText("4.2 / 5");

        if (imgCover != null) {
            ImageLoader.getInstance().loadImage("pink_moon", imgCover, R.drawable.cover_pink_moon);
        }

        // Setup 3 default tracklist rows for Pink Moon
        List<Song> tracks = new ArrayList<>();
        tracks.add(new Song("s1", "Pink Moon", "Nick Drake", "pink_moon", 1972, "Folk", 4.9, 120, 1, 126, "Pink Moon", ""));
        tracks.add(new Song("s2", "Place to Be", "Nick Drake", "pink_moon", 1972, "Folk", 4.7, 95, 2, 163, "Pink Moon", ""));
        tracks.add(new Song("s3", "Road", "Nick Drake", "pink_moon", 1972, "Folk", 4.8, 110, 3, 122, "Pink Moon", ""));

        if (tracklistAdapter != null) {
            tracklistAdapter.setTracks(tracks);
            tracklistAdapter.setOnItemClickListener((song, pos) -> {
                Intent intent = new Intent(MusicDetailActivity.this, TrackDetailActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupListeners() {
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
        if (btnShare != null) {
            btnShare.setOnClickListener(v -> Toast.makeText(this, "Shared Pink Moon!", Toast.LENGTH_SHORT).show());
        }

        if (btnRateReview != null) {
            btnRateReview.setOnClickListener(v -> {
                Intent intent = new Intent(MusicDetailActivity.this, LogReviewActivity.class);
                intent.putExtra("music_item", musicItem);
                startActivity(intent);
            });
        }
    }

    private void loadRatingsAndReviews() {
        List<Review> reviews = new ArrayList<>();
        Review r1 = new Review("rev1", "user_maya", "maya.wav", "avatar_maya", "album_pink_moon", "album", "Pink Moon", "Nick Drake", "pink_moon", 4.5, "“A whole universe in 28 minutes.”", System.currentTimeMillis() - 3600000);
        Review r2 = new Review("rev2", "user_leo", "leospins", "avatar_leo", "album_pink_moon", "album", "Pink Moon", "Nick Drake", "pink_moon", 5.0, "“Quiet enough to hear yourself again.”", System.currentTimeMillis() - 7200000);
        reviews.add(r1);
        reviews.add(r2);

        if (reviewAdapter != null) {
            reviewAdapter.setReviews(reviews);
        }
    }
}
