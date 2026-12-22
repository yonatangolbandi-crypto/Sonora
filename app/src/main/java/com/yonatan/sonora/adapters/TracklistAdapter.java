package com.yonatan.sonora.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yonatan.sonora.R;
import com.yonatan.sonora.models.OnItemClickListener;
import com.yonatan.sonora.models.Song;
import com.yonatan.sonora.utils.AudioPreviewPlayer;

import java.util.ArrayList;
import java.util.List;

/**
 * מתאם RecyclerView לרשימת שירים (Tracklist) בעמוד פרטי האלבום/ההוצאה.
 *
 * Tracklist adapter for Album / Release detail view.
 */
public class TracklistAdapter extends RecyclerView.Adapter<TracklistAdapter.TrackViewHolder> {

    private final List<Song> tracks = new ArrayList<>();
    private OnItemClickListener<Song> clickListener;

    public void setTracks(List<Song> newTracks) {
        this.tracks.clear();
        if (newTracks != null) {
            this.tracks.addAll(newTracks);
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(OnItemClickListener<Song> listener) {
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public TrackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_track, parent, false);
        return new TrackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrackViewHolder holder, int position) {
        holder.bind(tracks.get(position), position + 1);
    }

    @Override
    public int getItemCount() {
        return tracks.size();
    }

    class TrackViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvTrackNum;
        private final TextView tvTrackTitle;
        private final TextView tvTrackArtist;
        private final TextView tvTrackDuration;
        private final ImageButton btnPlayTrack;

        public TrackViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTrackNum = itemView.findViewById(R.id.tvTrackNum);
            tvTrackTitle = itemView.findViewById(R.id.tvTrackTitle);
            tvTrackArtist = itemView.findViewById(R.id.tvTrackArtist);
            tvTrackDuration = itemView.findViewById(R.id.tvTrackDuration);
            btnPlayTrack = itemView.findViewById(R.id.btnPlayTrack);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && clickListener != null) {
                    clickListener.onItemClick(tracks.get(pos), pos);
                }
            });
        }

        public void bind(Song song, int trackNumber) {
            tvTrackNum.setText(String.valueOf(song.getTrackNumber() > 0 ? song.getTrackNumber() : trackNumber));
            tvTrackTitle.setText(song.getTitle());
            tvTrackArtist.setText(song.getArtist());
            tvTrackDuration.setText(song.getFormattedDuration());

            if (song.getPreviewUrl() != null && !song.getPreviewUrl().isEmpty()) {
                btnPlayTrack.setVisibility(View.VISIBLE);
                btnPlayTrack.setOnClickListener(v -> {
                    AudioPreviewPlayer player = AudioPreviewPlayer.getInstance();
                    boolean wasPlaying = player.isPlaying() && song.getPreviewUrl().equals(player.getCurrentPlayingUrl());
                    player.playOrPause(song.getPreviewUrl(), song.getTitle());
                    btnPlayTrack.setImageResource(!wasPlaying ? R.drawable.ic_pause : R.drawable.ic_play);
                });
            } else {
                btnPlayTrack.setVisibility(View.GONE);
            }
        }
    }
}
