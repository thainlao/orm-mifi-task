package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class QuestionDto {
    private QuestionDto() { }
    public record Input(@NotNull @Positive Long quizId, @NotBlank @Size(max = 10000) String prompt, @NotNull @Min(1) @Max(100000) Integer position, @NotNull @Min(1) @Max(1000) Integer points) { }
    public record View(Long id, Long quizId, String prompt, Integer position, Integer points) {
        public static View from(Question e) {
            return new View(e.getId(), e.getQuiz().getId(), e.getPrompt(), e.getPosition(), e.getPoints());
        }
    }
}
