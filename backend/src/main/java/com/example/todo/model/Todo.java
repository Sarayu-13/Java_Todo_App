package com.example.todo.model;

import java.util.Date;

public class Todo {
    private Long id;
    private String title;
    private boolean completed;
    private Date createdAt;  // legacy: should use java.time.Instant or LocalDateTime

    public Todo() {
        this.createdAt = new Date();  // legacy: mutable Date, not thread-safe
    }

    public Todo(Long id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.createdAt = new Date();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    // legacy: StringBuffer instead of StringBuilder (StringBuffer is synchronized, unnecessary here)
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("Todo[id=");
        sb.append(id);
        sb.append(", title=");
        sb.append(title);
        sb.append(", completed=");
        sb.append(completed);
        sb.append("]");
        return sb.toString();
    }
}
