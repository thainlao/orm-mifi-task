package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class CourseModuleDto {
    private CourseModuleDto() { }
    public record Input(@NotNull @Positive Long courseId, @NotBlank @Size(max = 200) String title, @NotNull @Min(1) @Max(100000) Integer position) { }
    public record View(Long id, Long courseId, String title, Integer position) {
        public static View from(CourseModule e) {
            return new View(e.getId(), e.getCourse().getId(), e.getTitle(), e.getPosition());
        }
    }
}
