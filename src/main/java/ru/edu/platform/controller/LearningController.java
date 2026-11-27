package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.*;
import ru.edu.platform.service.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api")
public class LearningController {
    private final EnrollmentService enrollment;
    private final HomeworkService homework;
    private final QuizLearningService quizzes;
    private final CourseTreeService tree;
    private final ActivityService activity;
    public LearningController(EnrollmentService enrollment, HomeworkService homework, QuizLearningService quizzes, CourseTreeService tree, ActivityService activity) {
        this.enrollment = enrollment; this.homework = homework; this.quizzes = quizzes; this.tree = tree; this.activity = activity;
    }
    private <T> ResponseEntity<T> created(String path, Long id, T value) { return ResponseEntity.created(URI.create("/api/"+path+"/"+id)).body(value); }
    @GetMapping("/courses/{id}/tree") public LearningDto.CourseTree tree(@PathVariable @Positive Long id) { return tree.tree(id); }
    @PostMapping("/enrollments") public ResponseEntity<EnrollmentDto.View> enroll(@Valid @RequestBody LearningDto.Enroll input) { var v = enrollment.enroll(input); return created("enrollments",v.id(),v); }
    @GetMapping("/enrollments") public List<EnrollmentDto.View> enrollments() { return enrollment.list(); }
    @GetMapping("/enrollments/{id}") public EnrollmentDto.View enrollment(@PathVariable @Positive Long id) { return enrollment.get(id); }
    @DeleteMapping("/enrollments/{id}") public ResponseEntity<Void> unenroll(@PathVariable @Positive Long id) { enrollment.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/users/{id}/courses") public List<CourseDto.View> courses(@PathVariable @Positive Long id) { return enrollment.courses(id); }
    @GetMapping("/courses/{id}/students") public List<UserAccountDto.View> students(@PathVariable @Positive Long id) { return enrollment.students(id); }
    @PostMapping("/submissions") public ResponseEntity<SubmissionDto.View> submit(@Valid @RequestBody LearningDto.Submit input) { var v = homework.submit(input); return created("submissions",v.id(),v); }
    @GetMapping("/submissions") public List<SubmissionDto.View> submissions(@RequestParam(required=false) @Positive Long assignmentId,@RequestParam(required=false) @Positive Long studentId) { return homework.list(assignmentId,studentId); }
    @GetMapping("/submissions/{id}") public SubmissionDto.View submission(@PathVariable @Positive Long id) { return homework.get(id); }
    @PutMapping("/submissions/{id}/grade") public SubmissionDto.View grade(@PathVariable @Positive Long id,@Valid @RequestBody LearningDto.Grade input) { return homework.grade(id,input); }
    @DeleteMapping("/submissions/{id}") public ResponseEntity<Void> deleteSubmission(@PathVariable @Positive Long id) { homework.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/quizzes/{id}/take") public LearningDto.QuizView quiz(@PathVariable @Positive Long id) { return quizzes.publicQuiz(id); }
    @PostMapping("/quizzes/{id}/attempts") public ResponseEntity<LearningDto.AttemptView> attempt(@PathVariable @Positive Long id,@Valid @RequestBody LearningDto.Attempt input) { var v = quizzes.attempt(id,input); return created("quiz-submissions",v.result().id(),v); }
    @GetMapping("/quiz-submissions") public List<QuizSubmissionDto.View> attempts(@RequestParam(required=false) @Positive Long quizId,@RequestParam(required=false) @Positive Long studentId) { return quizzes.list(quizId,studentId); }
    @GetMapping("/quiz-submissions/{id}") public LearningDto.AttemptView attempt(@PathVariable @Positive Long id) { return quizzes.get(id); }
    @DeleteMapping("/quiz-submissions/{id}") public ResponseEntity<Void> deleteAttempt(@PathVariable @Positive Long id) { quizzes.delete(id); return ResponseEntity.noContent().build(); }
    @PostMapping("/progress") public ResponseEntity<LessonProgressDto.View> complete(@Valid @RequestBody LearningDto.Progress input) { var v = activity.complete(input); return created("progress",v.id(),v); }
    @GetMapping("/progress") public List<LessonProgressDto.View> progressList(@RequestParam(required=false) @Positive Long studentId) { return activity.progressList(studentId); }
    @GetMapping("/progress/{id}") public LessonProgressDto.View progress(@PathVariable @Positive Long id) { return activity.progress(id); }
    @DeleteMapping("/progress/{id}") public ResponseEntity<Void> deleteProgress(@PathVariable @Positive Long id) { activity.deleteProgress(id); return ResponseEntity.noContent().build(); }
    @PostMapping("/reviews") public ResponseEntity<CourseReviewDto.View> review(@Valid @RequestBody LearningDto.Review input) { var v = activity.review(input); return created("reviews",v.id(),v); }
    @GetMapping("/reviews") public List<CourseReviewDto.View> reviews(@RequestParam(required=false) @Positive Long courseId) { return activity.reviews(courseId); }
    @GetMapping("/reviews/{id}") public CourseReviewDto.View review(@PathVariable @Positive Long id) { return activity.review(id); }
    @PutMapping("/reviews/{id}") public CourseReviewDto.View editReview(@PathVariable @Positive Long id,@Valid @RequestBody LearningDto.ReviewEdit input) { return activity.editReview(id,input); }
    @DeleteMapping("/reviews/{id}") public ResponseEntity<Void> deleteReview(@PathVariable @Positive Long id) { activity.deleteReview(id); return ResponseEntity.noContent().build(); }
}
