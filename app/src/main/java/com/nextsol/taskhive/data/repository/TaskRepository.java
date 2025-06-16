package com.nextsol.taskhive.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.nextsol.taskhive.data.local.Models.TaskModel;
import com.nextsol.taskhive.data.local.Models.TeacherTaskModel;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public interface OnTaskCreatedListener {
        void onSuccess();
        void onFailure(String error);
    }

    public interface OnTasksRetrievedListener {
        void onSuccess(List<TeacherTaskModel> tasks);
        void onFailure(String error);
    }
    public void createTask(TeacherTaskModel task, OnTaskCreatedListener listener) {
        db.collection("tasks")
                .document(task.getTaskId())
                .set(task)
                .addOnSuccessListener(unused -> listener.onSuccess())
                .addOnFailureListener(e -> listener.onFailure(e.getMessage()));
    }

    public void getTasksForTeacher(String teacherId, OnTasksRetrievedListener listener) {
        db.collection("tasks")
                .whereEqualTo("teacherId", teacherId)
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TeacherTaskModel> taskList = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        TeacherTaskModel task = doc.toObject(TeacherTaskModel.class);
                        taskList.add(task);
                    }
                    listener.onSuccess(taskList);
                })
                .addOnFailureListener(e -> listener.onFailure(e.getMessage()));
    }

    public void getTasksForStudent(String className, OnTasksRetrievedListener listener) {
        db.collection("tasks")
                .whereEqualTo("className", className)
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TeacherTaskModel> taskList = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        TeacherTaskModel task = doc.toObject(TeacherTaskModel.class);
                        taskList.add(task);
                    }
                    listener.onSuccess(taskList);
                })
                .addOnFailureListener(e -> listener.onFailure(e.getMessage()));
    }

    public void getAllTasks(OnTasksRetrievedListener listener) {
        db.collection("tasks")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TeacherTaskModel> taskList = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        TeacherTaskModel task = doc.toObject(TeacherTaskModel.class);
                        taskList.add(task);
                    }
                    listener.onSuccess(taskList);
                })
                .addOnFailureListener(e -> listener.onFailure(e.getMessage()));
    }


}



