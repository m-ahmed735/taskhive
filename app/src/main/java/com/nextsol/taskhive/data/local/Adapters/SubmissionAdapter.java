package com.nextsol.taskhive.data.local.Adapters;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;
import com.nextsol.taskhive.databinding.ItemSubmissionBinding;

import java.text.SimpleDateFormat;
import java.util.*;

public class SubmissionAdapter extends RecyclerView.Adapter<SubmissionAdapter.SubmissionViewHolder> {

    private final List<TaskSubmissionModel> submissions = new ArrayList<>();

    private static OnSubmissionClickListener listener;

    public interface OnSubmissionClickListener {
        void onSubmissionClick(TaskSubmissionModel submission);
    }
    public void setSubmissions(List<TaskSubmissionModel> newSubmissions) {
        submissions.clear();
        submissions.addAll(newSubmissions);
        notifyDataSetChanged();
    }
    public void setOnSubmissionClickListener(OnSubmissionClickListener listener) {
        this.listener = listener;
    }


    @NonNull
    @Override
    public SubmissionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SubmissionViewHolder(
                ItemSubmissionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull SubmissionViewHolder holder, int position) {
        holder.bind(submissions.get(position));
    }

    @Override
    public int getItemCount() {
        return submissions.size();
    }

    static class SubmissionViewHolder extends RecyclerView.ViewHolder {
        private final ItemSubmissionBinding binding;

        SubmissionViewHolder(ItemSubmissionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
        void bind(TaskSubmissionModel submission) {
            binding.tvStudentName.setText(submission.getStudentName());

            String formattedTime = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                    .format(new Date(submission.getSubmissionTimeMillis()));
            binding.tvSubmissionTime.setText("Submitted: " + formattedTime);

            binding.tvSubmissionText.setText(submission.getSubmissionText());

            // External file link handling
            if (submission.getExternalFileLink() != null && !submission.getExternalFileLink().isEmpty()) {
                binding.tvExternalLink.setVisibility(View.VISIBLE);
                binding.tvExternalLink.setOnClickListener(v -> {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(submission.getExternalFileLink()));
                    v.getContext().startActivity(browserIntent);
                });
            } else {
                binding.tvExternalLink.setVisibility(View.GONE);
            }

            if (submission.getMarks() >= 0) {
                binding.tvMarks.setText("Marks: " + submission.getMarks());
                binding.tvMarks.setTextColor(binding.getRoot().getResources().getColor(android.R.color.holo_green_dark));
                binding.tvMarks.setTypeface(null, android.graphics.Typeface.BOLD);
                binding.getRoot().setAlpha(0.6f); // Dim if graded
            } else {
                binding.tvMarks.setText("Marks: Not graded");
                binding.tvMarks.setTextColor(binding.getRoot().getResources().getColor(android.R.color.darker_gray));
                binding.tvMarks.setTypeface(null, android.graphics.Typeface.ITALIC);
                binding.getRoot().setAlpha(1.0f); // Full if not graded
            }

            // FEEDBACK section with visual highlight
            if (submission.getFeedback() != null && !submission.getFeedback().isEmpty()) {
                binding.tvFeedback.setText("Feedback: " + submission.getFeedback());
                binding.tvFeedback.setTextColor(binding.getRoot().getResources().getColor(android.R.color.holo_blue_dark));
                binding.tvFeedback.setTypeface(null, android.graphics.Typeface.BOLD);
            } else {
                binding.tvFeedback.setText("Feedback: No feedback");
                binding.tvFeedback.setTextColor(binding.getRoot().getResources().getColor(android.R.color.darker_gray));
                binding.tvFeedback.setTypeface(null, android.graphics.Typeface.ITALIC);
            }

            // 🔁 Handle click (grading trigger)
            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onSubmissionClick(submission);
                }
            });
        }

    }
}
