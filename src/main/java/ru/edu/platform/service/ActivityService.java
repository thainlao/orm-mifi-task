package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.time.Instant;
import java.util.List;
@Service
@Transactional(readOnly = true)
public class ActivityService {
    private final LessonProgressRepository progress;
    private final CourseReviewRepository reviews;
    private final LessonRepository lessons;
    private final CourseRepository courses;
    private final EnrollmentService enrollment;
    private final Lookup lookup;
    public ActivityService(LessonProgressRepository progress, CourseReviewRepository reviews, LessonRepository lessons, CourseRepository courses, EnrollmentService enrollment, Lookup lookup) {
        this.progress = progress; this.reviews = reviews; this.lessons = lessons; this.courses = courses; this.enrollment = enrollment; this.lookup = lookup;
    }
    @Transactional public LessonProgressDto.View complete(LearningDto.Progress input) {
        Lesson lesson = lookup.require(lessons,input.lessonId(),"Lesson"); UserAccount student = enrollment.requireEnrolled(input.studentId(),lesson.getModule().getCourse().getId());
        if (progress.existsByLesson_IdAndStudent_Id(lesson.getId(),student.getId())) { throw DomainException.conflict("Lesson already completed"); }
        LessonProgress p = new LessonProgress(); p.setLesson(lesson); p.setStudent(student); p.setCompletedAt(Instant.now()); return LessonProgressDto.View.from(progress.saveAndFlush(p));
    }
    public LessonProgressDto.View progress(Long id) { return LessonProgressDto.View.from(lookup.require(progress,id,"Progress")); }
    public List<LessonProgressDto.View> progressList(Long studentId) { return (studentId == null ? progress.findAll() : progress.findAllByStudent_Id(studentId)).stream().map(LessonProgressDto.View::from).toList(); }
    @Transactional public void deleteProgress(Long id) { progress.delete(lookup.require(progress,id,"Progress")); progress.flush(); }
    @Transactional public CourseReviewDto.View review(LearningDto.Review input) {
        Course c = lookup.require(courses,input.courseId(),"Course"); UserAccount student = enrollment.requireEnrolled(input.studentId(),c.getId());
        if (reviews.existsByCourse_IdAndStudent_Id(c.getId(),student.getId())) { throw DomainException.conflict("Course already reviewed"); }
        CourseReview r = new CourseReview(); r.setCourse(c); r.setStudent(student); r.setRating(input.rating()); r.setComment(input.comment()); return CourseReviewDto.View.from(reviews.saveAndFlush(r));
    }
    @Transactional public CourseReviewDto.View editReview(Long id, LearningDto.ReviewEdit input) { CourseReview r = lookup.require(reviews,id,"Review"); r.setRating(input.rating()); r.setComment(input.comment()); return CourseReviewDto.View.from(reviews.saveAndFlush(r)); }
    public CourseReviewDto.View review(Long id) { return CourseReviewDto.View.from(lookup.require(reviews,id,"Review")); }
    public List<CourseReviewDto.View> reviews(Long courseId) { return (courseId == null ? reviews.findAll() : reviews.findAllByCourse_Id(courseId)).stream().map(CourseReviewDto.View::from).toList(); }
    @Transactional public void deleteReview(Long id) { reviews.delete(lookup.require(reviews,id,"Review")); reviews.flush(); }
}
