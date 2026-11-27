package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
    List<QuizSubmission> findAllByQuiz_Id(Long id);
    List<QuizSubmission> findAllByStudent_Id(Long id);
}
