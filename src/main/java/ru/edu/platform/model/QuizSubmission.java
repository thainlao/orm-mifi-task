package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "quiz_submissions")
public class QuizSubmission extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private UserAccount student;
    @Column(nullable = false)
    private Instant submittedAt;
    @Column(nullable = false)
    private Integer score;
    @Column(nullable = false)
    private Integer maxScore;
    @OneToMany(mappedBy = "submission", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizAnswer> answers = new ArrayList<>();
    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz value) { this.quiz = value; }
    public UserAccount getStudent() { return student; }
    public void setStudent(UserAccount value) { this.student = value; }
    public Instant getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Instant value) { this.submittedAt = value; }
    public Integer getScore() { return score; }
    public void setScore(Integer value) { this.score = value; }
    public Integer getMaxScore() { return maxScore; }
    public void setMaxScore(Integer value) { this.maxScore = value; }
}
