package com.nextsol.taskhive.presentation.student;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.nextsol.taskhive.R;

public class MyTasksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_tasks);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /*
        private void submitTask(String taskId, String submissionText) {
    String studentId = FirebaseAuth.getInstance().getCurrentUser().getUid();
    String studentName = "Ali Raza"; // Ideally fetched from FirebaseUser or Firestore user profile

    TaskSubmissionModel model = new TaskSubmissionModel();
    model.setTaskId(taskId);
    model.setStudentId(studentId);
    model.setStudentName(studentName);
    model.setSubmissionText(submissionText);
    model.setSubmissionTimeMillis(System.currentTimeMillis());

    SubmissionRepository submissionRepository = new SubmissionRepository();
    submissionRepository.submitTask(model, new SubmissionRepository.OnSubmissionCallback() {
        @Override
        public void onSuccess() {
            Toast.makeText(context, "Task Submitted", Toast.LENGTH_SHORT).show();
            finish();
        }

        @Override
        public void onFailure(String errorMessage) {
            Toast.makeText(context, "Failed: " + errorMessage, Toast.LENGTH_SHORT).show();
        }
    });
}

         */
    }
}