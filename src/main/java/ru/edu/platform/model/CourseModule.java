package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "course_modules", uniqueConstraints = {@UniqueConstraint(columnNames = {"course_id", "position"})})
public class CourseModule extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false)
    private Integer position;
    @OneToMany(mappedBy = "module", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lesson> lessons = new ArrayList<>();
    public Course getCourse() { return course; }
    public void setCourse(Course value) { this.course = value; }
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public Integer getPosition() { return position; }
    public void setPosition(Integer value) { this.position = value; }
}
