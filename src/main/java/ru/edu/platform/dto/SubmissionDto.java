package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class SubmissionDto {
    private SubmissionDto() { }
    public record View(Long id, Long assignmentId, Long studentId, String content, Instant submittedAt, Integer score, String feedback) {
        public static View from(Submission e) {
            return new View(e.getId(), e.getAssignment().getId(), e.getStudent().getId(), e.getContent(), e.getSubmittedAt(), e.getScore(), e.getFeedback());
        }
    }
}
