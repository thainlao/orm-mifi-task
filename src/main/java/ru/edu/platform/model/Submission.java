package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "submissions", uniqueConstraints = {@UniqueConstraint(columnNames = {"assignment_id", "student_id"})})
public class Submission extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private UserAccount student;
    @Column(nullable = false, length = 10000)
    private String content;
    @Column(nullable = false)
    private Instant submittedAt;
    @Column
    private Integer score;
    @Column(length = 2000)
    private String feedback;
    public Assignment getAssignment() { return assignment; }
    public void setAssignment(Assignment value) { this.assignment = value; }
    public UserAccount getStudent() { return student; }
    public void setStudent(UserAccount value) { this.student = value; }
    public String getContent() { return content; }
    public void setContent(String value) { this.content = value; }
    public Instant getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Instant value) { this.submittedAt = value; }
    public Integer getScore() { return score; }
    public void setScore(Integer value) { this.score = value; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String value) { this.feedback = value; }
}
