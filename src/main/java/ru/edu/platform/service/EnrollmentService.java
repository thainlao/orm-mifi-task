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
public class EnrollmentService {
    private final EnrollmentRepository enrollments;
    private final UserAccountRepository users;
    private final CourseRepository courses;
    private final Lookup lookup;
    public EnrollmentService(EnrollmentRepository enrollments, UserAccountRepository users, CourseRepository courses, Lookup lookup) {
        this.enrollments = enrollments; this.users = users; this.courses = courses; this.lookup = lookup;
    }
    public UserAccount student(Long id) { return lookup.role(lookup.require(users,id,"User"),Role.STUDENT); }
    public UserAccount requireEnrolled(Long studentId, Long courseId) {
        UserAccount student = student(studentId);
        if (!enrollments.existsByStudent_IdAndCourse_Id(studentId,courseId)) { throw DomainException.forbidden("Student is not enrolled in course"); }
        return student;
    }
    @Transactional
    public EnrollmentDto.View enroll(LearningDto.Enroll input) {
        UserAccount student = student(input.studentId()); Course course = lookup.require(courses,input.courseId(),"Course");
        if (enrollments.existsByStudent_IdAndCourse_Id(student.getId(),course.getId())) { throw DomainException.conflict("Already enrolled"); }
        Enrollment e = new Enrollment(); e.setStudent(student); e.setCourse(course); e.setEnrolledAt(Instant.now());
        return EnrollmentDto.View.from(enrollments.saveAndFlush(e));
    }
    public EnrollmentDto.View get(Long id) { return EnrollmentDto.View.from(lookup.require(enrollments,id,"Enrollment")); }
    public List<EnrollmentDto.View> list() { return enrollments.findAll().stream().map(EnrollmentDto.View::from).toList(); }
    @Transactional public void delete(Long id) { enrollments.delete(lookup.require(enrollments,id,"Enrollment")); enrollments.flush(); }
    public List<CourseDto.View> courses(Long studentId) { student(studentId); return enrollments.findAllByStudent_Id(studentId).stream().map(e -> CourseDto.View.from(e.getCourse())).toList(); }
    public List<UserAccountDto.View> students(Long courseId) { lookup.require(courses,courseId,"Course"); return enrollments.findAllByCourse_Id(courseId).stream().map(e -> UserAccountDto.View.from(e.getStudent())).toList(); }
}
