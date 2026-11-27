package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "course_reviews", uniqueConstraints = {@UniqueConstraint(columnNames = {"course_id", "student_id"})})
public class CourseReview extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private UserAccount student;
    @Column(nullable = false)
    private Integer rating;
    @Column(nullable = false, length = 10000)
    private String comment;
    public Course getCourse() { return course; }
    public void setCourse(Course value) { this.course = value; }
    public UserAccount getStudent() { return student; }
    public void setStudent(UserAccount value) { this.student = value; }
    public Integer getRating() { return rating; }
    public void setRating(Integer value) { this.rating = value; }
    public String getComment() { return comment; }
    public void setComment(String value) { this.comment = value; }
}
