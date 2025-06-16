package com.nextsol.taskhive.data.local.Adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.GradedTask;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class GradedTaskAdapter extends RecyclerView.Adapter<GradedTaskAdapter.GradedTaskViewHolder> {

    private List<GradedTask> gradedTaskList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(GradedTask gradedTask);
    }

    public GradedTaskAdapter(List<GradedTask> gradedTaskList, OnItemClickListener listener) {
        this.gradedTaskList = gradedTaskList;
        this.listener = listener;
    }

    public void updateData(List<GradedTask> newGradedTasks) {
        this.gradedTaskList.clear();
        this.gradedTaskList.addAll(newGradedTasks);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public GradedTaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_graded_task, parent, false);
        return new GradedTaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GradedTaskViewHolder holder, int position) {
        GradedTask gradedTask = gradedTaskList.get(position);
        holder.textCourseName.setText(gradedTask.getCourseName());
        holder.textTaskTitle.setText(gradedTask.getTaskTitle());
        holder.textGrade.setText("Grade: " + gradedTask.getGrade());

        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        if (gradedTask.getGradedAt() != null) {
            holder.textGradedDate.setText("Graded: " + sdf.format(gradedTask.getGradedAt()));
        } else {
            holder.textGradedDate.setText("Graded: N/A");
        }

        // Apply color based on grade (simple example, you might need more complex logic)
        if (gradedTask.getGrade() != null) {
            if (gradedTask.getGrade().startsWith("A") || gradedTask.getGrade().startsWith("B") || gradedTask.getGrade().startsWith("C")) {
                holder.textGrade.setTextColor(holder.itemView.getContext().getColor(R.color.grade_good_color));
            } else {
                holder.textGrade.setTextColor(holder.itemView.getContext().getColor(R.color.grade_bad_color));
            }
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(gradedTask);
            }
        });
    }

    @Override
    public int getItemCount() {
        return gradedTaskList.size();
    }

    static class GradedTaskViewHolder extends RecyclerView.ViewHolder {
        TextView textCourseName;
        TextView textTaskTitle;
        TextView textGrade;
        TextView textGradedDate;

        GradedTaskViewHolder(@NonNull View itemView) {
            super(itemView);
       //     textCourseName = itemView.findViewById(R.id.text_course_name_graded);
         //   textTaskTitle = itemView.findViewById(R.id.text_task_title_graded);
            textGrade = itemView.findViewById(R.id.text_grade);
            textGradedDate = itemView.findViewById(R.id.text_graded_date);
        }
    }
}