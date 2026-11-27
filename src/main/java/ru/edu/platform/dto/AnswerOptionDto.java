package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class AnswerOptionDto {
    private AnswerOptionDto() { }
    public record Input(@NotNull @Positive Long questionId, @NotBlank @Size(max = 2000) String text, @NotNull Boolean correct) { }
    public record View(Long id, Long questionId, String text, Boolean correct) {
        public static View from(AnswerOption e) {
            return new View(e.getId(), e.getQuestion().getId(), e.getText(), e.getCorrect());
        }
    }
}
