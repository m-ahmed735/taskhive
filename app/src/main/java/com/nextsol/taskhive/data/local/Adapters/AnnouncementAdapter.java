package com.nextsol.taskhive.data.local.Adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.Announcement;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class AnnouncementAdapter extends RecyclerView.Adapter<AnnouncementAdapter.AnnouncementViewHolder> {

    private List<Announcement> announcementList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Announcement announcement);
    }

    public AnnouncementAdapter(List<Announcement> announcementList, OnItemClickListener listener) {
        this.announcementList = announcementList;
        this.listener = listener;
    }

    public void updateData(List<Announcement> newAnnouncements) {
        this.announcementList.clear();
        this.announcementList.addAll(newAnnouncements);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AnnouncementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_announcement, parent, false);
        return new AnnouncementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnnouncementViewHolder holder, int position) {
        Announcement announcement = announcementList.get(position);
        holder.textAnnouncementTitle.setText(announcement.getTitle());
        holder.textAnnouncementSnippet.setText(announcement.getContent());

        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        String senderDate = announcement.getPostedBy() + " - " + sdf.format(announcement.getTimestamp());
        holder.textAnnouncementSenderDate.setText(senderDate);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(announcement);
            }
        });
    }

    @Override
    public int getItemCount() {
        return announcementList.size();
    }

    static class AnnouncementViewHolder extends RecyclerView.ViewHolder {
        TextView textAnnouncementTitle;
        TextView textAnnouncementSenderDate;
        TextView textAnnouncementSnippet;

        AnnouncementViewHolder(@NonNull View itemView) {
            super(itemView);
            textAnnouncementTitle = itemView.findViewById(R.id.text_announcement_title);
            textAnnouncementSenderDate = itemView.findViewById(R.id.text_announcement_sender_date);
            textAnnouncementSnippet = itemView.findViewById(R.id.text_announcement_snippet);
        }
    }
}
