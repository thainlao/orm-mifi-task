package ru.edu.platform.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
public final class LearningDto {
    private LearningDto() { }
    public record Enroll(@NotNull @Positive Long studentId, @NotNull @Positive Long courseId) { }
    public record Submit(@NotNull @Positive Long assignmentId, @NotNull @Positive Long studentId, @NotBlank @Size(max=10000) String content) { }
    public record Grade(@NotNull @Positive Long teacherId, @NotNull @Min(0) Integer score, @NotBlank @Size(max=2000) String feedback) { }
    public record Answer(@NotNull @Positive Long questionId, @NotNull @Positive Long optionId) { }
    public record Attempt(@NotNull @Positive Long studentId, @NotNull @Size(min=1,max=500) List<@NotNull @Valid Answer> answers) { }
    public record Progress(@NotNull @Positive Long studentId, @NotNull @Positive Long lessonId) { }
    public record Review(@NotNull @Positive Long studentId, @NotNull @Positive Long courseId, @NotNull @Min(1) @Max(5) Integer rating, @NotBlank @Size(max=10000) String comment) { }
    public record ReviewEdit(@NotNull @Min(1) @Max(5) Integer rating, @NotBlank @Size(max=10000) String comment) { }
    public record PublicOption(Long id, String text) { }
    public record PublicQuestion(Long id, String prompt, Integer position, Integer points, List<PublicOption> options) { }
    public record QuizView(QuizDto.View quiz, List<PublicQuestion> questions) { }
    public record AttemptView(QuizSubmissionDto.View result, List<QuizAnswerDto.View> answers) { }
    public record LessonTree(LessonDto.View lesson, List<MaterialDto.View> materials, List<AssignmentDto.View> assignments, List<QuizDto.View> quizzes) { }
    public record ModuleTree(CourseModuleDto.View module, List<LessonTree> lessons) { }
    public record CourseTree(CourseDto.View course, CategoryDto.View category, UserAccountDto.View teacher, List<ModuleTree> modules) { }
}
