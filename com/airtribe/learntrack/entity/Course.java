package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Course {
    private int id;
    private String title;
    private String description;
    private boolean active;

    // Constructor with auto-generated ID
    public Course(String title, String description, boolean active) {
        this.id = IdGenerator.generateCourseId();
        this.title = title;
        this.description = description;
        this.active = active;
    }

    // Getters & Setters
    public int getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void deactivate() { this.active = false; }
    public void activate() { this.active = true; }

    @Override
    public String toString() {
        return "Course [id=" + id + ", title=" + title + ", description=" + description + ", active=" + active + "]";
    }
}