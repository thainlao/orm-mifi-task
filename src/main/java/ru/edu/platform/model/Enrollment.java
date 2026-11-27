package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "enrollments", uniqueConstraints = {@UniqueConstraint(columnNames = {"student_id", "course_id"})})
public class Enrollment extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private UserAccount student;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    @Column(nullable = false)
    private Instant enrolledAt;
    public UserAccount getStudent() { return student; }
    public void setStudent(UserAccount value) { this.student = value; }
    public Course getCourse() { return course; }
    public void setCourse(Course value) { this.course = value; }
    public Instant getEnrolledAt() { return enrolledAt; }
    public void setEnrolledAt(Instant value) { this.enrolledAt = value; }
}
