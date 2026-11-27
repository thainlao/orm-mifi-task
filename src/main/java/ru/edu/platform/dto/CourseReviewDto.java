package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class CourseReviewDto {
    private CourseReviewDto() { }
    public record View(Long id, Long courseId, Long studentId, Integer rating, String comment) {
        public static View from(CourseReview e) {
            return new View(e.getId(), e.getCourse().getId(), e.getStudent().getId(), e.getRating(), e.getComment());
        }
    }
}
