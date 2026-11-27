package ru.edu.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.edu.platform.model.*;
import java.util.*;
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findAllByAssignment_Id(Long id);
    List<Submission> findAllByStudent_Id(Long id);
    boolean existsByAssignment_IdAndStudent_Id(Long assignmentId, Long studentId);
}
