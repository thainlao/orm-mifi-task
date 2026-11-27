package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class CourseDto {
    private CourseDto() { }
    public record Input(@NotBlank @Size(max = 200) String title, @NotBlank @Size(max = 10000) String description, @NotNull @Positive Long categoryId, @NotNull @Positive Long teacherId, @NotNull @Size(max = 100) Set<@NotNull @Positive Long> tagIds) { }
    public record View(Long id, String title, String description, Long categoryId, Long teacherId, Set<Long> tagIds) {
        public static View from(Course e) {
            return new View(e.getId(), e.getTitle(), e.getDescription(), e.getCategory().getId(), e.getTeacher().getId(), e.getTags().stream().map(Tag::getId).collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new)));
        }
    }
}
