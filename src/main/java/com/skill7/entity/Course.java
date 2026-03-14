package com.skill7.entity;

import jakarta.persistence.*;

// Task 1: Course entity with fields courseId, title, duration, fee
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int duration;   // in hours

    @Column(nullable = false)
    private double fee;

    // ── Constructors ────────────────────────────────────
    public Course() {}

    public Course(String title, int duration, double fee) {
        this.title    = title;
        this.duration = duration;
        this.fee      = fee;
    }

    // ── Getters & Setters ───────────────────────────────
    public Long getCourseId()              { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getTitle()              { return title; }
    public void setTitle(String title)    { this.title = title; }

    public int getDuration()              { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getFee()                { return fee; }
    public void setFee(double fee)        { this.fee = fee; }

    @Override
    public String toString() {
        return "Course{courseId=" + courseId + ", title='" + title
                + "', duration=" + duration + ", fee=" + fee + "}";
    }
}
