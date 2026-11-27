package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {
    List<AnswerOption> findAllByQuestion_Id(Long id);
}
