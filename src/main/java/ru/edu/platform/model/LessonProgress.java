package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "lesson_progress", uniqueConstraints = {@UniqueConstraint(columnNames = {"lesson_id", "student_id"})})
public class LessonProgress extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lesson_id", nullable = false)
    private Lesson lesson;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private UserAccount student;
    @Column(nullable = false)
    private Instant completedAt;
    public Lesson getLesson() { return lesson; }
    public void setLesson(Lesson value) { this.lesson = value; }
    public UserAccount getStudent() { return student; }
    public void setStudent(UserAccount value) { this.student = value; }
    public Instant getCompletedAt() { return completedAt; }
    public void setCompletedAt(Instant value) { this.completedAt = value; }
}
