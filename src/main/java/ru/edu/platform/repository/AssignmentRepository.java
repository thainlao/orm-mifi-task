package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findAllByLesson_Id(Long id);
}
