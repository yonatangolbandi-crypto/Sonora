package com.yonatan.sonora.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.yonatan.sonora.R;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Song;

/**
 * מסך פרטי שיר (Screen 5: TRACK DETAIL).
 * מציג עטיפת אלבום משולבת עם תקליט ויניל (168x168 sleeve + 164px disc), מטא-דאטה,
 * דירוג אישי 4½ / 5, ציון קהילתי 4.5 / 5 עם דיאגרמה, כפתורי פעולה "Log Song", "Add to List", "View Lyrics",
 * וכרטיס אלבום אב (Parent Album Card) המפנה לעמוד פרטי האלבום.
 *
 * Screen 5: Track Detail Activity matching exact baseline frame.
 */
public class TrackDetailActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private View btnFromAlbum, cardParentAlbum;
    private Button btnLogSong, btnViewFullAlbum;

    private Song song;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_detail);

        btnBack = findViewById(R.id.btnTrackBack);
        btnFromAlbum = findViewById(R.id.btnFromAlbum);
        cardParentAlbum = findViewById(R.id.cardParentAlbum);
        btnLogSong = findViewById(R.id.btnLogSong);
        btnViewFullAlbum = findViewById(R.id.btnViewFullAlbum);

        setupListeners();
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        View.OnClickListener openAlbumClick = v -> {
            Release pinkMoon = MockRepository.getInstance().getReleaseById("album_darkside");
            Intent intent = new Intent(TrackDetailActivity.this, MusicDetailActivity.class);
            if (pinkMoon != null) {
                intent.putExtra("music_item", pinkMoon);
            }
            startActivity(intent);
        };

        if (btnFromAlbum != null) btnFromAlbum.setOnClickListener(openAlbumClick);
        if (btnViewFullAlbum != null) btnViewFullAlbum.setOnClickListener(openAlbumClick);
        if (cardParentAlbum != null) cardParentAlbum.setOnClickListener(openAlbumClick);

        if (btnLogSong != null) {
            btnLogSong.setOnClickListener(v -> {
                Intent intent = new Intent(TrackDetailActivity.this, LogReviewActivity.class);
                startActivity(intent);
            });
        }
    }
}
