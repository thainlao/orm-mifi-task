package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findAllByLesson_Id(Long id);
}
