package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface QuizAnswerRepository extends JpaRepository<QuizAnswer, Long> {
    List<QuizAnswer> findAllBySubmission_Id(Long id);
    List<QuizAnswer> findAllByQuestion_Id(Long id);
    List<QuizAnswer> findAllByOption_Id(Long id);
    boolean existsBySubmission_IdAndQuestion_Id(Long submissionId, Long questionId);
}
