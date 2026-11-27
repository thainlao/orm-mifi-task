package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.Comparator;
@Service
@Transactional(readOnly = true)
public class CourseTreeService {
    private final CourseRepository courses;
    private final CourseModuleRepository modules;
    private final LessonRepository lessons;
    private final MaterialRepository materials;
    private final AssignmentRepository assignments;
    private final QuizRepository quizzes;
    private final Lookup lookup;
    public CourseTreeService(CourseRepository courses, CourseModuleRepository modules, LessonRepository lessons, MaterialRepository materials, AssignmentRepository assignments, QuizRepository quizzes, Lookup lookup) {
        this.courses = courses; this.modules = modules; this.lessons = lessons; this.materials = materials; this.assignments = assignments; this.quizzes = quizzes; this.lookup = lookup;
    }
    public LearningDto.CourseTree tree(Long id) {
        Course c = lookup.require(courses,id,"Course");
        return new LearningDto.CourseTree(CourseDto.View.from(c),CategoryDto.View.from(c.getCategory()),UserAccountDto.View.from(c.getTeacher()),modules.findAllByCourse_Id(id).stream().sorted(Comparator.comparing(CourseModule::getPosition)).map(m -> new LearningDto.ModuleTree(CourseModuleDto.View.from(m),lessons.findAllByModule_Id(m.getId()).stream().sorted(Comparator.comparing(Lesson::getPosition)).map(l -> new LearningDto.LessonTree(LessonDto.View.from(l),materials.findAllByLesson_Id(l.getId()).stream().map(MaterialDto.View::from).toList(),assignments.findAllByLesson_Id(l.getId()).stream().map(AssignmentDto.View::from).toList(),quizzes.findAllByLesson_Id(l.getId()).stream().map(QuizDto.View::from).toList())).toList())).toList());
    }
}
