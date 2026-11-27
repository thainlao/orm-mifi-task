package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class QuizService extends CrudService<Quiz, QuizDto.Input, QuizDto.View> {
    private final LessonRepository refLesson;
    public QuizService(QuizRepository repository, Lookup lookup, LessonRepository refLesson) {
        super(repository, lookup, Quiz::new, "Quiz");
        this.refLesson = refLesson;
    }
    @Override protected QuizDto.View view(Quiz entity) { return QuizDto.View.from(entity); }
    @Override protected void apply(Quiz e, QuizDto.Input input) {
        if (e.getId() != null && !e.getLesson().getId().equals(input.lessonId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setLesson(lookup.require(refLesson, input.lessonId(), "Lesson"));
        e.setTitle(input.title());
        e.setDescription(input.description());
    }
}
