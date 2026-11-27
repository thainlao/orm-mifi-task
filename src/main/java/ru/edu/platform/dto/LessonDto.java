package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class LessonDto {
    private LessonDto() { }
    public record Input(@NotNull @Positive Long moduleId, @NotBlank @Size(max = 200) String title, @NotBlank @Size(max = 10000) String content, @NotNull @Min(1) @Max(100000) Integer position) { }
    public record View(Long id, Long moduleId, String title, String content, Integer position) {
        public static View from(Lesson e) {
            return new View(e.getId(), e.getModule().getId(), e.getTitle(), e.getContent(), e.getPosition());
        }
    }
}
