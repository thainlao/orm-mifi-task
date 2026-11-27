package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "answer_options")
public class AnswerOption extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    @Column(nullable = false, length = 2000)
    private String text;
    @Column(nullable = false)
    private Boolean correct;
    public Question getQuestion() { return question; }
    public void setQuestion(Question value) { this.question = value; }
    public String getText() { return text; }
    public void setText(String value) { this.text = value; }
    public Boolean getCorrect() { return correct; }
    public void setCorrect(Boolean value) { this.correct = value; }
}
