package com.nextsol.taskhive.data.local.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R; // Make sure this points to your R file
import com.nextsol.taskhive.data.local.Models.QuickStat;

import java.util.List;

public class QuickStatAdapter extends RecyclerView.Adapter<QuickStatAdapter.QuickStatViewHolder> {

    private List<QuickStat> quickStatList;

    public QuickStatAdapter(List<QuickStat> quickStatList) {
        this.quickStatList = quickStatList;
    }

    public void updateData(List<QuickStat> newStats) {
        this.quickStatList.clear();
        this.quickStatList.addAll(newStats);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public QuickStatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quick_stat, parent, false);
        return new QuickStatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuickStatViewHolder holder, int position) {
        QuickStat stat = quickStatList.get(position);
        holder.statIcon.setImageResource(stat.getIconResId());
        holder.statCount.setText(String.valueOf(stat.getCount()));
        holder.statLabel.setText(stat.getLabel());

        // Implement click listener for each stat card if needed
        holder.itemView.setOnClickListener(v -> {
            // Handle click, e.g., navigate to filtered task list
            // Toast.makeText(v.getContext(), "Clicked " + stat.getLabel(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return quickStatList.size();
    }

    static class QuickStatViewHolder extends RecyclerView.ViewHolder {
        ImageView statIcon;
        TextView statCount;
        TextView statLabel;

        QuickStatViewHolder(@NonNull View itemView) {
            super(itemView);
            statIcon = itemView.findViewById(R.id.stat_icon);
            statCount = itemView.findViewById(R.id.stat_count);
            statLabel = itemView.findViewById(R.id.stat_label);
        }
    }
}
