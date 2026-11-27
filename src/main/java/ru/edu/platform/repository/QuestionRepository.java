package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findAllByQuiz_Id(Long id);
    boolean existsByQuiz_IdAndPosition(Long quizId, Integer position);
}
