package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class AssignmentService extends CrudService<Assignment, AssignmentDto.Input, AssignmentDto.View> {
    private final LessonRepository refLesson;
    public AssignmentService(AssignmentRepository repository, Lookup lookup, LessonRepository refLesson) {
        super(repository, lookup, Assignment::new, "Assignment");
        this.refLesson = refLesson;
    }
    @Override protected AssignmentDto.View view(Assignment entity) { return AssignmentDto.View.from(entity); }
    @Override protected void apply(Assignment e, AssignmentDto.Input input) {
        if (e.getId() != null && !e.getLesson().getId().equals(input.lessonId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setLesson(lookup.require(refLesson, input.lessonId(), "Lesson"));
        e.setTitle(input.title());
        e.setDescription(input.description());
        if (e.getId() != null && !e.getMaxScore().equals(input.maxScore())) { throw DomainException.conflict("Maximum score is immutable"); }
        e.setMaxScore(input.maxScore());
    }
}
