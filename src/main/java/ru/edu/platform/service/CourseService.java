package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class CourseService extends CrudService<Course, CourseDto.Input, CourseDto.View> {
    private final CategoryRepository refCategory;
    private final UserAccountRepository refUserAccount;
    private final TagRepository refTag;
    public CourseService(CourseRepository repository, Lookup lookup, CategoryRepository refCategory, UserAccountRepository refUserAccount, TagRepository refTag) {
        super(repository, lookup, Course::new, "Course");
        this.refCategory = refCategory;
        this.refUserAccount = refUserAccount;
        this.refTag = refTag;
    }
    @Override protected CourseDto.View view(Course entity) { return CourseDto.View.from(entity); }
    @Override protected void apply(Course e, CourseDto.Input input) {
        e.setTitle(input.title());
        e.setDescription(input.description());
        e.setCategory(lookup.require(refCategory, input.categoryId(), "Category"));
        e.setTeacher(lookup.role(lookup.require(refUserAccount, input.teacherId(), "UserAccount"), Role.TEACHER));
        Set<Tag> tags = new LinkedHashSet<>();
        for (Long tagId : input.tagIds()) { tags.add(lookup.require(refTag, tagId, "Tag")); }
        e.setTags(tags);
    }
}
