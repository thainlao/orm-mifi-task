package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findAllByStudent_Id(Long id);
    List<Enrollment> findAllByCourse_Id(Long id);
    boolean existsByStudent_IdAndCourse_Id(Long studentId, Long courseId);
}
