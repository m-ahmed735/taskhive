package com.nextsol.taskhive.presentation.student;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.nextsol.taskhive.R;
import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;
import com.nextsol.taskhive.data.repository.SubmissionRepository;

import com.nextsol.taskhive.R;

public class SubmitTaskActivity extends AppCompatActivity {

    private TextView textTaskTitle;
    private EditText editSubmissionText;
    private Button buttonSubmitTask;

    private SubmissionRepository submissionRepository;

    private String taskId, taskTitle, className, teacherId;
    private String studentId = "21-arid-735"; // Replace with actual session-authenticated ID
    private String studentName = "Ahmed";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_submit_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textTaskTitle = findViewById(R.id.text_task_title);
        editSubmissionText = findViewById(R.id.edit_submission_text);
        buttonSubmitTask = findViewById(R.id.button_submit_task);

        // Get data from intent
        taskId = getIntent().getStringExtra("taskId");
        taskTitle = getIntent().getStringExtra("taskTitle");
        className = getIntent().getStringExtra("className");
        teacherId = getIntent().getStringExtra("teacherId");

        textTaskTitle.setText(taskTitle);

        submissionRepository = new SubmissionRepository();

        buttonSubmitTask.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        String submissionText = editSubmissionText.getText().toString().trim();

        if (submissionText.isEmpty()) {
            editSubmissionText.setError("Submission cannot be empty");
            return;
        }

        TaskSubmissionModel submission = new TaskSubmissionModel();
        submission.setTaskId(taskId);
        submission.setStudentId(studentId);
        submission.setStudentName(studentName);
        submission.setSubmissionText(submissionText);
        submission.setSubmissionTimeMillis(System.currentTimeMillis());

        submissionRepository.submitTask(submission, new SubmissionRepository.OnSubmissionCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(SubmitTaskActivity.this, "Task submitted successfully!", Toast.LENGTH_SHORT).show();
                finish(); // Close activity after submission
            }

            @Override
            public void onFailure(String errorMessage) {
                Toast.makeText(SubmitTaskActivity.this, "Failed to submit: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}