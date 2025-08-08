package com.example.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Assessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Long courseId;
    private LocalDate date;

    // Getters
    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Long getCourseId() {
        return courseId;
    }
    public LocalDate getDate() {
        return date;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
