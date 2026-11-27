package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class QuizSubmissionDto {
    private QuizSubmissionDto() { }
    public record View(Long id, Long quizId, Long studentId, Instant submittedAt, Integer score, Integer maxScore) {
        public static View from(QuizSubmission e) {
            return new View(e.getId(), e.getQuiz().getId(), e.getStudent().getId(), e.getSubmittedAt(), e.getScore(), e.getMaxScore());
        }
    }
}
