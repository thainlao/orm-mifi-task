package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
    List<CourseReview> findAllByCourse_Id(Long id);
    List<CourseReview> findAllByStudent_Id(Long id);
    boolean existsByCourse_IdAndStudent_Id(Long courseId, Long studentId);
}
