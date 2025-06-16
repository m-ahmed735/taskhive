package com.nextsol.taskhive.presentation.student;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Adapters.SubmissionAdapter;
import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;
import com.nextsol.taskhive.data.repository.SubmissionRepository;
import com.nextsol.taskhive.presentation.util.MessageUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskDetailsActivity extends AppCompatActivity {

    private TextView tvTitle, tvDescription, tvClass, tvDueDate;
    private RecyclerView recyclerView;
    private SubmissionAdapter adapter;
    private SubmissionRepository submissionRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_task_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        submissionRepository = new SubmissionRepository();
        tvTitle = findViewById(R.id.tvTitle);
        tvDescription = findViewById(R.id.tvDescription);
        tvClass = findViewById(R.id.tvClass);
        tvDueDate = findViewById(R.id.tvDueDate);
        recyclerView = findViewById(R.id.recyclerViewSubmissions);

        // Setup recycler
        adapter = new SubmissionAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        adapter.setOnSubmissionClickListener(submission -> {
            if (submission.getMarks() == -1) {
                showGradeDialog(submission);
            } else {
                MessageUtils.showToast(this, "This submission is already graded.");
            }
        });

        // Get task data
        String taskId = getIntent().getStringExtra("taskId");
        tvTitle.setText(getIntent().getStringExtra("title"));
        tvDescription.setText(getIntent().getStringExtra("description"));
        tvClass.setText("Class: " + getIntent().getStringExtra("className"));
        long dueMillis = getIntent().getLongExtra("dueDateMillis", 0);
        tvDueDate.setText("Due: " + new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date(dueMillis)));

        loadSubmissions(taskId);
    }

    private void loadSubmissions(String taskId) {
        submissionRepository.getSubmissionsByTask(taskId, new SubmissionRepository.OnSubmissionsLoadedListener() {
            @Override
            public void onSuccess(List<TaskSubmissionModel> submissions) {
                adapter.setSubmissions(submissions);
            }

            @Override
            public void onFailure(String errorMessage) {
                MessageUtils.showToast(TaskDetailsActivity.this,errorMessage);
            }
        });
    }

    private void showGradeDialog(TaskSubmissionModel submission) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_grade_submission, null);
        EditText etMarks = dialogView.findViewById(R.id.etMarks);
        EditText etFeedback = dialogView.findViewById(R.id.etFeedback);

        new AlertDialog.Builder(this)
                .setTitle("Grade Submission")
                .setView(dialogView)
                .setPositiveButton("Submit", (dialog, which) -> {
                    try {
                        int marks = Integer.parseInt(etMarks.getText().toString().trim());
                        String feedback = etFeedback.getText().toString().trim();

                        if (marks < 0 || marks > 100) {
                            MessageUtils.showToast(this, "Marks must be between 0 and 100.");
                            return;
                        }

                        submission.setMarks(marks);
                        submission.setFeedback(feedback);

                        submissionRepository.updateSubmission(submission, new SubmissionRepository.OnSubmissionUpdateListener() {
                            @Override
                            public void onSuccess() {
                                MessageUtils.showToast(TaskDetailsActivity.this, "Graded successfully.");
                                adapter.notifyDataSetChanged(); // Refresh display
                            }

                            @Override
                            public void onFailure(String errorMessage) {
                                MessageUtils.showToast(TaskDetailsActivity.this, errorMessage);
                            }
                        });

                    } catch (NumberFormatException e) {
                        MessageUtils.showToast(this, "Please enter valid marks.");
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

}