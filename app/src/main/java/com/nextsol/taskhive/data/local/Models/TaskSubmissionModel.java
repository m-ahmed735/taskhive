package com.nextsol.taskhive.data.local.Models;

public class TaskSubmissionModel {
    private String submissionId;
    private String taskId;
    private String studentId;
    private String studentName;
    private String submissionText;
    private long submissionTimeMillis;
    private String externalFileLink = "";
    private int marks = -1; // default -1 means not graded
    private String feedback = "";

    public TaskSubmissionModel() {
        // Needed for Firebase
    }

    public TaskSubmissionModel(String submissionId, String taskId, String studentId,
                               String studentName, String submissionText, long submissionTimeMillis,String externalFileLink) {
        this.submissionId = submissionId;
        this.taskId = taskId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.submissionText = submissionText;
        this.submissionTimeMillis = submissionTimeMillis;
        this.externalFileLink = externalFileLink;
    }

    public String getSubmissionId() { return submissionId; }
    public String getTaskId() { return taskId; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getSubmissionText() { return submissionText; }
    public long getSubmissionTimeMillis() { return submissionTimeMillis; }
    public String getExternalFileLink() { return externalFileLink; }
    public int getMarks() { return marks; }
    public String getFeedback() { return feedback; }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setSubmissionId(String submissionId) {
        this.submissionId = submissionId;
    }

    public void setSubmissionText(String submissionText) {
        this.submissionText = submissionText;
    }

    public void setSubmissionTimeMillis(long submissionTimeMillis) {
        this.submissionTimeMillis = submissionTimeMillis;
    }

    public void setExternalFileLink(String externalFileLink) {
        this.externalFileLink = externalFileLink;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
