package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class AssignmentDto {
    private AssignmentDto() { }
    public record Input(@NotNull @Positive Long lessonId, @NotBlank @Size(max = 200) String title, @NotBlank @Size(max = 10000) String description, @NotNull @Min(1) @Max(1000) Integer maxScore) { }
    public record View(Long id, Long lessonId, String title, String description, Integer maxScore) {
        public static View from(Assignment e) {
            return new View(e.getId(), e.getLesson().getId(), e.getTitle(), e.getDescription(), e.getMaxScore());
        }
    }
}
