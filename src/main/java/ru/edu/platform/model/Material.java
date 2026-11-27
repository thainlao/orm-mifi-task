package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "materials")
public class Material extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lesson_id", nullable = false)
    private Lesson lesson;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false, length = 2048)
    private String url;
    public Lesson getLesson() { return lesson; }
    public void setLesson(Lesson value) { this.lesson = value; }
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public String getUrl() { return url; }
    public void setUrl(String value) { this.url = value; }
}
