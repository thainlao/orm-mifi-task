package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "quiz_answers", uniqueConstraints = {@UniqueConstraint(columnNames = {"submission_id", "question_id"})})
public class QuizAnswer extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "submission_id", nullable = false)
    private QuizSubmission submission;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "option_id", nullable = false)
    private AnswerOption option;
    @Column(nullable = false)
    private Integer awardedPoints;
    public QuizSubmission getSubmission() { return submission; }
    public void setSubmission(QuizSubmission value) { this.submission = value; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question value) { this.question = value; }
    public AnswerOption getOption() { return option; }
    public void setOption(AnswerOption value) { this.option = value; }
    public Integer getAwardedPoints() { return awardedPoints; }
    public void setAwardedPoints(Integer value) { this.awardedPoints = value; }
}
