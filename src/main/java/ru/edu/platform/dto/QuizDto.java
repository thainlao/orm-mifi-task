package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class QuizDto {
    private QuizDto() { }
    public record Input(@NotNull @Positive Long lessonId, @NotBlank @Size(max = 200) String title, @NotBlank @Size(max = 10000) String description) { }
    public record View(Long id, Long lessonId, String title, String description) {
        public static View from(Quiz e) {
            return new View(e.getId(), e.getLesson().getId(), e.getTitle(), e.getDescription());
        }
    }
}
