package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class MaterialService extends CrudService<Material, MaterialDto.Input, MaterialDto.View> {
    private final LessonRepository refLesson;
    public MaterialService(MaterialRepository repository, Lookup lookup, LessonRepository refLesson) {
        super(repository, lookup, Material::new, "Material");
        this.refLesson = refLesson;
    }
    @Override protected MaterialDto.View view(Material entity) { return MaterialDto.View.from(entity); }
    @Override protected void apply(Material e, MaterialDto.Input input) {
        if (e.getId() != null && !e.getLesson().getId().equals(input.lessonId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setLesson(lookup.require(refLesson, input.lessonId(), "Lesson"));
        e.setTitle(input.title());
        e.setUrl(input.url());
    }
}
