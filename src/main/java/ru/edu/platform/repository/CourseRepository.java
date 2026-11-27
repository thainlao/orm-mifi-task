package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
import org.springframework.data.jpa.repository.EntityGraph;
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findAllByCategory_Id(Long id);
    List<Course> findAllByTeacher_Id(Long id);
    @Override @EntityGraph(attributePaths = {"category", "teacher", "tags"})
    Optional<Course> findById(Long id);
}
