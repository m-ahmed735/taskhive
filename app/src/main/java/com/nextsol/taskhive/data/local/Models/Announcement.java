package com.nextsol.taskhive.data.local.Models;

import com.google.firebase.firestore.DocumentId;
import java.util.Date;

public class Announcement {
    @DocumentId
    private String id;
    private String title;
    private String content;
    private String postedBy; // Teacher's name or ID
    private Date timestamp;
    private String courseId; // Optional: if announcements are course-specific

    public Announcement() {
        // Required for Firestore
    }

    // Add constructors, getters, and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getPostedBy() { return postedBy; }
    public void setPostedBy(String postedBy) { this.postedBy = postedBy; }
    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
}
