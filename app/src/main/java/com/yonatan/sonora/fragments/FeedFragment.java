package com.yonatan.sonora.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yonatan.sonora.R;
import com.yonatan.sonora.activities.MusicDetailActivity;
import com.yonatan.sonora.adapters.PopularWithFriendsAdapter;
import com.yonatan.sonora.adapters.ReviewAdapter;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.database.SonoraRepository;
import com.yonatan.sonora.models.LogEntry;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.PopularFriendItem;
import com.yonatan.sonora.models.Release;
import com.yonatan.sonora.models.Review;

import java.util.ArrayList;
import java.util.List;

/**
 * Screen 1: HOME FEED Fragment.
 * Features SONORA brand header, "Popular with Friends" carousel with 144x144 artwork & rating pills,
 * and "Recent Activity & Reviews" feed showing Maya Chen's Pink Moon review and leospins' Blue log.
 */
public class FeedFragment extends Fragment implements ReviewAdapter.OnReviewActionListener, PopularWithFriendsAdapter.OnPopularFriendActionListener {

    private RecyclerView rvPopularWithFriends;
    private RecyclerView rvFeed;
    private PopularWithFriendsAdapter popularAdapter;
    private ReviewAdapter reviewAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feed, container, false);

        rvPopularWithFriends = view.findViewById(R.id.rvPopularWithFriends);
        rvFeed = view.findViewById(R.id.rvFeed);

        setupPopularRecycler();
        setupFeedRecycler();
        loadData();

        return view;
    }

    private void setupPopularRecycler() {
        rvPopularWithFriends.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        popularAdapter = new PopularWithFriendsAdapter();
        popularAdapter.setOnPopularFriendActionListener(this);
        rvPopularWithFriends.setAdapter(popularAdapter);
    }

    private void setupFeedRecycler() {
        rvFeed.setLayoutManager(new LinearLayoutManager(getContext()));
        reviewAdapter = new ReviewAdapter();
        reviewAdapter.setOnReviewActionListener(this);
        rvFeed.setAdapter(reviewAdapter);
    }

    public void loadData() {
        // 1. Setup exact 3 "Popular with Friends" carousel items
        List<PopularFriendItem> popularItems = new ArrayList<>();

        Release blond = new Release("album_blond", "Blond", "Frank Ocean", "blond", "album", 2016, "R&B", 4.9, 1680, 17, 3600, "Boys Don't Cry");
        Release flowerBoy = new Release("album_flowerboy", "Flower Boy", "Tyler, the Creator", "flower_boy", "album", 2017, "Hip-Hop", 4.8, 1120, 14, 2800, "Columbia");
        Release blue = new Release("album_blue", "Blue", "Joni Mitchell", "blue", "album", 1971, "Folk", 4.9, 1340, 10, 2180, "Reprise");

        popularItems.add(new PopularFriendItem(blond, "user_maya", "maya.wav", "avatar_maya", 5.0, "rev1", "", R.drawable.cover_blond, R.drawable.avatar_maya));
        popularItems.add(new PopularFriendItem(flowerBoy, "user_leo", "leospins", "avatar_leo", 4.5, "rev2", "", R.drawable.cover_flower_boy, R.drawable.avatar_leo));
        popularItems.add(new PopularFriendItem(blue, "user_maya", "maya.wav", "avatar_maya", 5.0, "rev3", "", R.drawable.cover_blue, R.drawable.avatar_maya));

        popularAdapter.setItems(popularItems);

        // 2. Setup exact "Recent Activity & Reviews" items
        List<Review> feedReviews = new ArrayList<>();

        Review r1 = new Review("rev_pinkmoon", "user_maya", "maya.wav", "avatar_maya", "album_pink_moon", "album", "Pink Moon", "Nick Drake · 1972", "pink_moon", 4.5, "“A whole universe in 28 minutes. Still feels like a secret someone let me in on.”", System.currentTimeMillis() - 2 * 3600 * 1000L);
        r1.setLikesCount(24);
        r1.setCommentsCount(3);

        Review r2 = new Review("rev_blue", "user_leo", "leospins", "avatar_leo", "album_blue", "album", "Blue", "Joni Mitchell · 1971", "blue", 5.0, "“Sunday morning, coffee going cold. “A Case of You” on repeat. No notes.”", System.currentTimeMillis() - 4 * 3600 * 1000L);
        r2.setLikesCount(18);
        r2.setCommentsCount(2);

        feedReviews.add(r1);
        feedReviews.add(r2);

        // Include any new logs from MockRepository
        List<LogEntry> mockLogs = MockRepository.getInstance().getAllLogs();
        for (LogEntry log : mockLogs) {
            Review rev = log.toReview();
            if (!feedReviews.contains(rev)) {
                feedReviews.add(0, rev);
            }
        }

        reviewAdapter.setReviews(feedReviews);
    }

    private void openPinkMoonDetail() {
        Release pinkMoon = MockRepository.getInstance().getReleaseById("album_darkside");
        Intent intent = new Intent(getActivity(), MusicDetailActivity.class);
        if (pinkMoon != null) {
            intent.putExtra("music_item", pinkMoon);
        }
        startActivity(intent);
    }

    @Override
    public void onLikeClicked(Review review, int position) {
        review.setLiked(!review.isLiked());
        review.setLikesCount(review.isLiked() ? review.getLikesCount() + 1 : Math.max(0, review.getLikesCount() - 1));
        reviewAdapter.notifyItemChanged(position);
    }

    @Override
    public void onCommentClicked(Review review, int position) {}

    @Override
    public void onUserClicked(String userId) {}

    @Override
    public void onMusicItemClicked(String musicItemId) {
        openPinkMoonDetail();
    }

    @Override
    public void onPopularMusicItemClicked(MusicItem item) {
        openPinkMoonDetail();
    }

    @Override
    public void onPopularFriendClicked(String userId) {}
}
