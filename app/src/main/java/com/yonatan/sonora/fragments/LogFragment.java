package com.yonatan.sonora.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.yonatan.sonora.R;
import com.yonatan.sonora.adapters.MusicItemAdapter;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.models.LogEntry;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Review;
import com.yonatan.sonora.utils.ImageLoader;
import com.yonatan.sonora.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * פרגמנט תיעוד ודירוג מוזיקה (Log & Rate Fragment - Tab 3).
 * מאפשר בחירת הוצאת מוזיקה, דירוג כוכבים (כולל חצאי כוכבים 0.5-5.0),
 * בחירת תגי מצב רוח/הקשר (#LateNight, #Masterpiece וכו'), כתיבת ביקורת ופרסום בפיד וביומן.
 *
 * Log & Rate Screen matching 4-tab requirements.
 */
public class LogFragment extends Fragment {

    private EditText etSearchRelease;
    private ImageView imgSelectedCover;
    private TextView tvSelectedTitle, tvSelectedArtist;
    private Button btnChangeRelease;
    private RecyclerView rvSuggestions;

    private RatingBar ratingBar;
    private TextView tvRatingNumeric;

    private ChipGroup chipGroupMoods;
    private EditText etReviewText;
    private CheckBox cbRelisten;
    private Button btnSubmitLog;

    private MusicItemAdapter suggestionsAdapter;
    private SonoraRepository repository;
    private SessionManager sessionManager;
    private MockRepository mockRepo;

    private MusicItem currentSelectedRelease;
    private double currentRating = 4.5;

    public interface OnLogSubmittedListener {
        void onLogSubmitted();
    }

    private OnLogSubmittedListener logSubmittedListener;

    public void setOnLogSubmittedListener(OnLogSubmittedListener listener) {
        this.logSubmittedListener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_log, container, false);

        repository = SonoraRepository.getInstance(requireContext());
        sessionManager = SessionManager.getInstance(requireContext());
        mockRepo = MockRepository.getInstance();

        initViews(view);
        setupSuggestionsRecycler();
        setupListeners();

        // Default initial selection
        List<Release> releases = mockRepo.getAllReleases();
        if (!releases.isEmpty()) {
            selectRelease(releases.get(0));
        }

        return view;
    }

    private void initViews(View view) {
        etSearchRelease = view.findViewById(R.id.etLogSearchRelease);
        imgSelectedCover = view.findViewById(R.id.imgLogSelectedCover);
        tvSelectedTitle = view.findViewById(R.id.tvLogSelectedTitle);
        tvSelectedArtist = view.findViewById(R.id.tvLogSelectedArtist);
        btnChangeRelease = view.findViewById(R.id.btnChangeRelease);
        rvSuggestions = view.findViewById(R.id.rvLogSuggestions);

        ratingBar = view.findViewById(R.id.ratingBarLog);
        tvRatingNumeric = view.findViewById(R.id.tvLogRatingNumeric);

        chipGroupMoods = view.findViewById(R.id.chipGroupMoods);
        etReviewText = view.findViewById(R.id.etLogReviewText);
        cbRelisten = view.findViewById(R.id.cbLogRelisten);
        btnSubmitLog = view.findViewById(R.id.btnSubmitLog);
    }

    private void setupSuggestionsRecycler() {
        rvSuggestions.setLayoutManager(new LinearLayoutManager(getContext()));
        suggestionsAdapter = new MusicItemAdapter(MusicItemAdapter.VIEW_TYPE_LINEAR);
        suggestionsAdapter.setOnItemClickListener((item, position) -> {
            selectRelease(item);
            rvSuggestions.setVisibility(View.GONE);
            etSearchRelease.setText("");
        });
        rvSuggestions.setAdapter(suggestionsAdapter);
    }

    private void setupListeners() {
        etSearchRelease.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    performSearchSuggestions(s.toString());
                } else {
                    rvSuggestions.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnChangeRelease.setOnClickListener(v -> {
            etSearchRelease.requestFocus();
            etSearchRelease.setText("");
            performSearchSuggestions("");
        });

        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            currentRating = rating;
            tvRatingNumeric.setText(String.format(Locale.US, "%.1f ★", rating));
        });

        btnSubmitLog.setOnClickListener(v -> submitLog());
    }

    private void selectRelease(MusicItem item) {
        currentSelectedRelease = item;
        tvSelectedTitle.setText(item.getTitle());
        String metaText = item.getArtist() + " • " + item.getReleaseYear();
        tvSelectedArtist.setText(metaText);
        ImageLoader.getInstance().loadImage(item.getCoverUrl(), imgSelectedCover, R.drawable.ic_album);
    }

    private void performSearchSuggestions(String query) {
        repository.searchLocalMusic(query, "all", resultItems -> {
            if (isAdded()) {
                List<MusicItem> displayList = resultItems;
                if (displayList == null || displayList.isEmpty()) {
                    // Fallback to mock releases
                    displayList = new ArrayList<>(mockRepo.getAllReleases());
                }
                suggestionsAdapter.setItems(displayList);
                rvSuggestions.setVisibility(displayList.isEmpty() ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void submitLog() {
        if (currentSelectedRelease == null) {
            Toast.makeText(getContext(), "אנא בחר הוצאת מוזיקה לתיעוד", Toast.LENGTH_SHORT).show();
            return;
        }

        String reviewText = etReviewText.getText().toString().trim();
        List<String> selectedTags = getSelectedMoodTags();

        // Append selected mood tags to review text if not already present
        StringBuilder fullReview = new StringBuilder(reviewText);
        if (!selectedTags.isEmpty()) {
            if (fullReview.length() > 0) fullReview.append("\n\n");
            for (String tag : selectedTags) {
                fullReview.append(tag).append(" ");
            }
        }

        String textToSave = fullReview.toString().trim();
        if (textToSave.isEmpty()) {
            textToSave = "תיעוד ודירוג " + String.format(Locale.US, "%.1f", currentRating) + " כוכבים.";
        }

        String userId = sessionManager.getCurrentUserId();
        String username = sessionManager.getCurrentUsername();
        String avatar = sessionManager.getCurrentAvatarUrl();

        LogEntry logEntry = new LogEntry(
                UUID.randomUUID().toString(),
                userId, username, avatar,
                currentSelectedRelease.getId(),
                currentSelectedRelease.getItemType(),
                currentSelectedRelease.getTitle(),
                currentSelectedRelease.getArtist(),
                currentSelectedRelease.getCoverUrl(),
                currentRating,
                textToSave,
                selectedTags,
                cbRelisten.isChecked(),
                System.currentTimeMillis()
        );

        // Add to MockRepository in-memory feed
        mockRepo.addLogEntry(logEntry);

        // Save to Database
        Review rev = logEntry.toReview();
        repository.addReview(rev, success -> {
            if (isAdded()) {
                Toast.makeText(getContext(), "ההאזנה תועדה בהצלחה ביומן ובפיד! 🎉", Toast.LENGTH_LONG).show();
                etReviewText.setText("");
                chipGroupMoods.clearCheck();
                if (logSubmittedListener != null) {
                    logSubmittedListener.onLogSubmitted();
                }
            }
        });
    }

    private List<String> getSelectedMoodTags() {
        List<String> tags = new ArrayList<>();
        View root = getView();
        if (root == null) return tags;

        int[] chipIds = new int[]{
                R.id.chipLateNight, R.id.chipMasterpiece, R.id.chipChill,
                R.id.chipVinyl, R.id.chipDriving, R.id.chipRainyDay
        };
        for (int id : chipIds) {
            Chip chip = root.findViewById(id);
            if (chip != null && chip.isChecked()) {
                tags.add(chip.getText().toString());
            }
        }
        return tags;
    }
}
