package com.nextsol.taskhive.data.local.Models;

public class TeacherTaskModel
{
        private String taskId;
        private String title;
        private String description;
        private String className;
        private long dueDateMillis;
        private String teacherId;
        public TeacherTaskModel(){}

        public TeacherTaskModel(String taskId, String title, String description, String className, long dueDateMillis, String teacherId) {
            this.taskId = taskId;
            this.title = title;
            this.description = description;
            this.className = className;
            this.dueDateMillis = dueDateMillis;
            this.teacherId = teacherId;
        }

    public String getClassName() {
        return className;
    }

    public String getTitle() {
        return title;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public long getDueDateMillis() {
        return dueDateMillis;
    }

    public String getDescription() {
        return description;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDateMillis(long dueDateMillis) {
        this.dueDateMillis = dueDateMillis;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
}
