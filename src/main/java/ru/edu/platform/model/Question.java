package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "questions", uniqueConstraints = {@UniqueConstraint(columnNames = {"quiz_id", "position"})})
public class Question extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;
    @Column(nullable = false, length = 10000)
    private String prompt;
    @Column(nullable = false)
    private Integer position;
    @Column(nullable = false)
    private Integer points;
    @OneToMany(mappedBy = "question", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnswerOption> options = new ArrayList<>();
    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz value) { this.quiz = value; }
    public String getPrompt() { return prompt; }
    public void setPrompt(String value) { this.prompt = value; }
    public Integer getPosition() { return position; }
    public void setPosition(Integer value) { this.position = value; }
    public Integer getPoints() { return points; }
    public void setPoints(Integer value) { this.points = value; }
}
