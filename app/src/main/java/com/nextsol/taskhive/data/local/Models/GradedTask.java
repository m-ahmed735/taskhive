package com.nextsol.taskhive.data.local.Models;

import com.google.firebase.firestore.DocumentId;
import java.util.Date;

public class GradedTask {
    @DocumentId
    private String id;
    private String taskId; // Link to the original Task document
    private String studentId;
    private String grade; // e.g., "A+", "85/100"
    private String feedback;
    private Date gradedAt;
    private String courseName; // Redundant but useful for direct display
    private String taskTitle; // Redundant but useful for direct display

    public GradedTask() {
        // Required for Firestore
    }

    // Add constructors, getters, and setters
    // Example:
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public Date getGradedAt() { return gradedAt; }
    public void setGradedAt(Date gradedAt) { this.gradedAt = gradedAt; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }
}