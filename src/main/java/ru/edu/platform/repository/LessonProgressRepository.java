package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface LessonProgressRepository extends JpaRepository<LessonProgress, Long> {
    List<LessonProgress> findAllByLesson_Id(Long id);
    List<LessonProgress> findAllByStudent_Id(Long id);
    boolean existsByLesson_IdAndStudent_Id(Long lessonId, Long studentId);
}
