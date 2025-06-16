package com.nextsol.taskhive.data.local.Models;

public class TaskModel {
    private String id;
    private String title;
    private String className;
    private String deadline;

    public TaskModel() {}

    public TaskModel(String id, String title, String className, String deadline) {
        this.id = id;
        this.title = title;
        this.className = className;
        this.deadline = deadline;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public String getClassName() {
        return className;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getDeadline() {
        return deadline;
    }
    // Getters and Setters
}
