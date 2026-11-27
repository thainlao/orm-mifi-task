package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "lessons", uniqueConstraints = {@UniqueConstraint(columnNames = {"module_id", "position"})})
public class Lesson extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "module_id", nullable = false)
    private CourseModule module;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false, length = 10000)
    private String content;
    @Column(nullable = false)
    private Integer position;
    @OneToMany(mappedBy = "lesson", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Material> materials = new ArrayList<>();
    @OneToMany(mappedBy = "lesson", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Assignment> assignments = new ArrayList<>();
    @OneToMany(mappedBy = "lesson", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Quiz> quizzes = new ArrayList<>();
    public CourseModule getModule() { return module; }
    public void setModule(CourseModule value) { this.module = value; }
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public String getContent() { return content; }
    public void setContent(String value) { this.content = value; }
    public Integer getPosition() { return position; }
    public void setPosition(Integer value) { this.position = value; }
}
