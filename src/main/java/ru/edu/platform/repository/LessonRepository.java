package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findAllByModule_Id(Long id);
    boolean existsByModule_IdAndPosition(Long moduleId, Integer position);
}
