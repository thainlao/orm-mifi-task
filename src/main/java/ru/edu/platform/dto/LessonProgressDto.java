package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class LessonProgressDto {
    private LessonProgressDto() { }
    public record View(Long id, Long lessonId, Long studentId, Instant completedAt) {
        public static View from(LessonProgress e) {
            return new View(e.getId(), e.getLesson().getId(), e.getStudent().getId(), e.getCompletedAt());
        }
    }
}
