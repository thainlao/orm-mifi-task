package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class CourseModuleService extends CrudService<CourseModule, CourseModuleDto.Input, CourseModuleDto.View> {
    private final CourseRepository refCourse;
    public CourseModuleService(CourseModuleRepository repository, Lookup lookup, CourseRepository refCourse) {
        super(repository, lookup, CourseModule::new, "CourseModule");
        this.refCourse = refCourse;
    }
    @Override protected CourseModuleDto.View view(CourseModule entity) { return CourseModuleDto.View.from(entity); }
    @Override protected void apply(CourseModule e, CourseModuleDto.Input input) {
        if (e.getId() != null && !e.getCourse().getId().equals(input.courseId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setCourse(lookup.require(refCourse, input.courseId(), "Course"));
        e.setTitle(input.title());
        e.setPosition(input.position());
    }
}
