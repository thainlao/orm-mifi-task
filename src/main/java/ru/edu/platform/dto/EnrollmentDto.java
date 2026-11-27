package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class EnrollmentDto {
    private EnrollmentDto() { }
    public record View(Long id, Long studentId, Long courseId, Instant enrolledAt) {
        public static View from(Enrollment e) {
            return new View(e.getId(), e.getStudent().getId(), e.getCourse().getId(), e.getEnrolledAt());
        }
    }
}
