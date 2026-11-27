package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class QuizAnswerDto {
    private QuizAnswerDto() { }
    public record View(Long id, Long submissionId, Long questionId, Long optionId, Integer awardedPoints) {
        public static View from(QuizAnswer e) {
            return new View(e.getId(), e.getSubmission().getId(), e.getQuestion().getId(), e.getOption().getId(), e.getAwardedPoints());
        }
    }
}
