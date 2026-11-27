package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class LessonService extends CrudService<Lesson, LessonDto.Input, LessonDto.View> {
    private final CourseModuleRepository refCourseModule;
    public LessonService(LessonRepository repository, Lookup lookup, CourseModuleRepository refCourseModule) {
        super(repository, lookup, Lesson::new, "Lesson");
        this.refCourseModule = refCourseModule;
    }
    @Override protected LessonDto.View view(Lesson entity) { return LessonDto.View.from(entity); }
    @Override protected void apply(Lesson e, LessonDto.Input input) {
        if (e.getId() != null && !e.getModule().getId().equals(input.moduleId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setModule(lookup.require(refCourseModule, input.moduleId(), "CourseModule"));
        e.setTitle(input.title());
        e.setContent(input.content());
        e.setPosition(input.position());
    }
}
