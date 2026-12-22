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
import com.yonatan.sonora.data.MockRepository;
import com.yonatan.sonora.models.Release;

/**
 * Screen 4: PROFILE & DIARY Fragment (Maya Chen / @maya.wav).
 * Displays wordmark header, profile avatar & bio, followers count, "Favorite 4 Albums" grid,
 * three count summary cards, tab navigation, and October 2026 Diary entries list.
 */
public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        View rowDiaryPinkMoon = view.findViewById(R.id.rowDiaryPinkMoon);
        View imgFav1 = view.findViewById(R.id.imgFav1);

        View.OnClickListener openPinkMoon = v -> {
            Release pinkMoon = MockRepository.getInstance().getReleaseById("album_darkside");
            Intent intent = new Intent(getActivity(), MusicDetailActivity.class);
            if (pinkMoon != null) {
                intent.putExtra("music_item", pinkMoon);
            }
            startActivity(intent);
        };

        if (rowDiaryPinkMoon != null) rowDiaryPinkMoon.setOnClickListener(openPinkMoon);
        if (imgFav1 != null) imgFav1.setOnClickListener(openPinkMoon);

        return view;
    }
}
