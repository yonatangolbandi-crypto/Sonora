package com.yonatan.sonora.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.yonatan.sonora.R;
import com.yonatan.sonora.activities.MusicDetailActivity;
import com.yonatan.sonora.activities.TrackDetailActivity;
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.models.Release;

/**
 * Screen 6: SEARCH & EXPLORE Fragment.
 * Includes search input bar, filter chips ("All", "Songs", "Albums", "Artists", "Friends' Activity"),
 * "Top Rated Songs This Week" cards (Pink Moon #1, A Case of You #2, Ivy #3),
 * "Trending Albums" 2-column grid (Blond, Flower Boy, Pink Moon, Blue),
 * and "Browse by Genre / Vibe" grid (Shoegaze, Classic Rock, Electronic, Hip-Hop).
 */
public class DiscoverFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_discover, container, false);

        View cardTopSong1 = view.findViewById(R.id.cardTopSong1);
        View cardTrendingPinkMoon = view.findViewById(R.id.cardTrendingPinkMoon);

        if (cardTopSong1 != null) {
            cardTopSong1.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), TrackDetailActivity.class);
                startActivity(intent);
            });
        }

        if (cardTrendingPinkMoon != null) {
            cardTrendingPinkMoon.setOnClickListener(v -> {
                Release pinkMoon = MockRepository.getInstance().getReleaseById("album_darkside");
                Intent intent = new Intent(getActivity(), MusicDetailActivity.class);
                if (pinkMoon != null) {
                    intent.putExtra("music_item", pinkMoon);
                }
                startActivity(intent);
            });
        }

        return view;
    }
}
