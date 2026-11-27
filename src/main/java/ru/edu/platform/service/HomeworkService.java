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
public class HomeworkService {
    private final AssignmentRepository assignments;
    private final SubmissionRepository submissions;
    private final EnrollmentService enrollment;
    private final Lookup lookup;
    public HomeworkService(AssignmentRepository assignments, SubmissionRepository submissions, EnrollmentService enrollment, Lookup lookup) {
        this.assignments = assignments; this.submissions = submissions; this.enrollment = enrollment; this.lookup = lookup;
    }
    @Transactional
    public SubmissionDto.View submit(LearningDto.Submit input) {
        Assignment a = lookup.require(assignments,input.assignmentId(),"Assignment");
        UserAccount student = enrollment.requireEnrolled(input.studentId(),a.getLesson().getModule().getCourse().getId());
        if (submissions.existsByAssignment_IdAndStudent_Id(a.getId(),student.getId())) { throw DomainException.conflict("Assignment already submitted"); }
        Submission s = new Submission(); s.setAssignment(a); s.setStudent(student); s.setContent(input.content()); s.setSubmittedAt(Instant.now());
        return SubmissionDto.View.from(submissions.saveAndFlush(s));
    }
    @Transactional
    public SubmissionDto.View grade(Long id, LearningDto.Grade input) {
        Submission s = lookup.require(submissions,id,"Submission");
        if (!s.getAssignment().getLesson().getModule().getCourse().getTeacher().getId().equals(input.teacherId())) { throw DomainException.forbidden("Only course teacher may grade"); }
        if (input.score() < 0 || input.score() > s.getAssignment().getMaxScore()) { throw DomainException.invalid("Score outside assignment range"); }
        s.setScore(input.score()); s.setFeedback(input.feedback()); return SubmissionDto.View.from(submissions.saveAndFlush(s));
    }
    public SubmissionDto.View get(Long id) { return SubmissionDto.View.from(lookup.require(submissions,id,"Submission")); }
    public List<SubmissionDto.View> list(Long assignmentId, Long studentId) {
        List<Submission> values = assignmentId == null ? (studentId == null ? submissions.findAll() : submissions.findAllByStudent_Id(studentId)) : submissions.findAllByAssignment_Id(assignmentId);
        return values.stream().filter(s -> studentId == null || studentId.equals(s.getStudent().getId())).map(SubmissionDto.View::from).toList();
    }
    // Administrative correction; deleting a submission permits a new attempt.
    @Transactional public void delete(Long id) { submissions.delete(lookup.require(submissions,id,"Submission")); submissions.flush(); }
}
