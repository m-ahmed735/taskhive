package com.nextsol.taskhive.data.repository;


import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;
import com.nextsol.taskhive.data.local.Models.TaskSubmissionModel;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SubmissionRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final String COLLECTION_NAME = "submissions";

    public interface OnSubmissionsLoadedListener {
        void onSuccess(List<TaskSubmissionModel> submissions);
        void onFailure(String errorMessage);
    }

    public interface OnSubmissionCallback {
        void onSuccess();
        void onFailure(String errorMessage);
    }

    /**
     * Fetches all submissions for a specific task.
     */
    public void getSubmissionsByTask(String taskId, OnSubmissionsLoadedListener listener) {
        db.collection(COLLECTION_NAME)
                .whereEqualTo("taskId", taskId)
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TaskSubmissionModel> submissionList = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        TaskSubmissionModel model = doc.toObject(TaskSubmissionModel.class);
                        submissionList.add(model);
                    }
                    listener.onSuccess(submissionList);
                })
                .addOnFailureListener(e -> listener.onFailure("Failed to fetch submissions: " + e.getMessage()));
    }

    /**
     * Submits a task submission from a student.
     */
    public void submitTask(TaskSubmissionModel submissionModel, OnSubmissionCallback callback) {
        if (submissionModel.getSubmissionId() == null || submissionModel.getSubmissionId().isEmpty()) {
            submissionModel.setSubmissionId(UUID.randomUUID().toString());
        }

        db.collection(COLLECTION_NAME)
                .document(submissionModel.getSubmissionId())
                .set(submissionModel)
                .addOnSuccessListener(unused -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onFailure("Submission failed: " + e.getMessage()));
    }

    public void updateSubmission(TaskSubmissionModel submission, OnSubmissionUpdateListener listener) {
        db.collection("submissions").document(submission.getSubmissionId())
                .set(submission)
                .addOnSuccessListener(unused -> listener.onSuccess())
                .addOnFailureListener(e -> listener.onFailure("Failed to update submission: " + e.getMessage()));
    }

    public interface OnSubmissionUpdateListener {
        void onSuccess();
        void onFailure(String errorMessage);
    }

    public void getSubmissionsForStudent(String studentId, OnSubmissionsRetrievedListener listener) {
        db.collection(COLLECTION_NAME)
                .whereEqualTo("studentId", studentId)
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TaskSubmissionModel> submissionList = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        TaskSubmissionModel submission = doc.toObject(TaskSubmissionModel.class);
                        submissionList.add(submission);
                    }
                    listener.onSuccess(submissionList);
                })
                .addOnFailureListener(e -> listener.onFailure("Failed to fetch submissions: " + e.getMessage()));
    }
    public interface OnSubmissionsRetrievedListener {
        void onSuccess(List<TaskSubmissionModel> submissions);
        void onFailure(String error);
    }

}
