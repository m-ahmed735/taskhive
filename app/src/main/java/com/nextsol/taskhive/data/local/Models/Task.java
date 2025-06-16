package com.nextsol.taskhive.data.local.Models;

import com.google.firebase.firestore.DocumentId;
import java.util.Date;

public class Task {
    @DocumentId
    private String id; // Firestore document ID
    private String title;
    private String description;
    private String courseName;
    private Date dueDate;
    private String assignedTo; // Student UID
    private String status; // e.g., "assigned", "submitted", "graded"
    // Add more fields as per your task creation logic

    public Task() {
        // Required for Firestore
    }

    // Constructor for creating new tasks (without ID initially)
    public Task(String title, String description, String courseName, Date dueDate, String assignedTo, String status) {
        this.title = title;
        this.description = description;
        this.courseName = courseName;
        this.dueDate = dueDate;
        this.assignedTo = assignedTo;
        this.status = status;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
