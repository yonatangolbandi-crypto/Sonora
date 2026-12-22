package com.yonatan.sonora.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.imageview.ShapeableImageView;
import com.yonatan.sonora.R;
import com.yonatan.sonora.models.MusicItem;
import com.yonatan.sonora.models.PopularFriendItem;
import com.yonatan.sonora.utils.FormatUtils;
import com.yonatan.sonora.utils.ImageLoader;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for the "Popular with Friends" horizontal carousel.
 * Displays album artwork with a pill badge showing the friend's avatar and star rating.
 */
public class PopularWithFriendsAdapter extends RecyclerView.Adapter<PopularWithFriendsAdapter.ViewHolder> {

    public interface OnPopularFriendActionListener {
        void onPopularMusicItemClicked(MusicItem item);
        void onPopularFriendClicked(String userId);
    }

    private final List<PopularFriendItem> items = new ArrayList<>();
    private OnPopularFriendActionListener listener;

    public void setItems(List<PopularFriendItem> newItems) {
        this.items.clear();
        if (newItems != null) {
            this.items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    public void setOnPopularFriendActionListener(OnPopularFriendActionListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_popular_with_friends, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imgCover;
        private final View layoutFriendPill;
        private final ShapeableImageView imgAvatar;
        private final TextView tvStars;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCover = itemView.findViewById(R.id.imgPopularCover);
            layoutFriendPill = itemView.findViewById(R.id.layoutFriendPill);
            imgAvatar = itemView.findViewById(R.id.imgFriendAvatar);
            tvStars = itemView.findViewById(R.id.tvFriendRatingStars);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && listener != null) {
                    listener.onPopularMusicItemClicked(items.get(pos).getMusicItem());
                }
            });

            layoutFriendPill.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && listener != null) {
                    listener.onPopularFriendClicked(items.get(pos).getFriendUserId());
                }
            });
        }

        public void bind(PopularFriendItem item) {
            if (item.getCoverResId() != 0) {
                imgCover.setImageResource(item.getCoverResId());
            } else {
                ImageLoader.getInstance().loadImage(item.getCoverUrl(), imgCover, R.drawable.ic_album);
            }

            if (item.getAvatarResId() != 0) {
                imgAvatar.setImageResource(item.getAvatarResId());
            } else {
                ImageLoader.getInstance().loadImage(item.getFriendAvatarUrl(), imgAvatar, R.drawable.ic_profile);
            }

            String starsText = FormatUtils.getStarsString(item.getRating());
            tvStars.setText(starsText);
        }
    }
}
