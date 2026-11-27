package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class MaterialDto {
    private MaterialDto() { }
    public record Input(@NotNull @Positive Long lessonId, @NotBlank @Size(max = 200) String title, @NotBlank @Size(max = 2048) @Pattern(regexp = "https?://\\S+", message = "URL must start with http:// or https://") String url) { }
    public record View(Long id, Long lessonId, String title, String url) {
        public static View from(Material e) {
            return new View(e.getId(), e.getLesson().getId(), e.getTitle(), e.getUrl());
        }
    }
}
