package ru.edu.platform.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.platform.model.Role;
import ru.edu.platform.dto.*;
import ru.edu.platform.service.*;
import ru.edu.platform.repository.UserAccountRepository;
import java.util.Set;
import java.util.List;
@Component
@ConditionalOnProperty(name="app.seed",havingValue="true")
public class DemoData implements CommandLineRunner {
    private final UserAccountRepository repository;
    private final UserAccountService users;
    private final UserProfileService profiles;
    private final CategoryService categories;
    private final TagService tags;
    private final CourseService courses;
    private final CourseModuleService modules;
    private final LessonService lessons;
    private final MaterialService materials;
    private final AssignmentService assignments;
    private final QuizService quizzes;
    private final QuestionService questions;
    private final AnswerOptionService options;
    private final EnrollmentService enrollment;
    private final HomeworkService homework;
    private final QuizLearningService quizLearning;
    private final ActivityService activity;
    public DemoData(UserAccountRepository repository, UserAccountService users, UserProfileService profiles, CategoryService categories, TagService tags, CourseService courses, CourseModuleService modules, LessonService lessons, MaterialService materials, AssignmentService assignments, QuizService quizzes, QuestionService questions, AnswerOptionService options, EnrollmentService enrollment, HomeworkService homework, QuizLearningService quizLearning, ActivityService activity) {
        this.repository = repository; this.users = users; this.profiles = profiles; this.categories = categories; this.tags = tags; this.courses = courses; this.modules = modules; this.lessons = lessons; this.materials = materials; this.assignments = assignments; this.quizzes = quizzes; this.questions = questions; this.options = options; this.enrollment = enrollment; this.homework = homework; this.quizLearning = quizLearning; this.activity = activity;
    }
    @Override @Transactional public void run(String... args) {
        if (repository.count() != 0) { return; }
        var teacher = users.create(new UserAccountDto.Input("teacher@example.test","Анна Смирнова",Role.TEACHER));
        var student = users.create(new UserAccountDto.Input("student@example.test","Иван Петров",Role.STUDENT));
        var second = users.create(new UserAccountDto.Input("student2@example.test","Мария Орлова",Role.STUDENT));
        profiles.create(new UserProfileDto.Input(teacher.id(),"Преподаватель Java","Москва"));
        profiles.create(new UserProfileDto.Input(student.id(),"Изучаю ORM","Москва"));
        var category = categories.create(new CategoryDto.Input("Программирование","Разработка приложений"));
        var tag = tags.create(new TagDto.Input("Java")); var orm = tags.create(new TagDto.Input("ORM"));
        var course = courses.create(new CourseDto.Input("Java ORM: от модели до API","Практический курс по JPA и Hibernate",category.id(),teacher.id(),Set.of(tag.id(),orm.id())));
        var module = modules.create(new CourseModuleDto.Input(course.id(),"Основы JPA",1));
        var lesson = lessons.create(new LessonDto.Input(module.id(),"Сущности и связи","Entity, первичные ключи, внешние ключи, типы отношений.",1));
        var lesson2 = lessons.create(new LessonDto.Input(module.id(),"Транзакции","Границы транзакций и persistence context.",2));
        materials.create(new MaterialDto.Input(lesson.id(),"Спецификация Jakarta Persistence","https://jakarta.ee/specifications/persistence/"));
        var assignment = assignments.create(new AssignmentDto.Input(lesson.id(),"Модель курса","Опишите связи между курсом, модулем и уроком.",100));
        var quiz = quizzes.create(new QuizDto.Input(lesson.id(),"Проверка знаний","Выберите один ответ на каждый вопрос."));
        var q = questions.create(new QuestionDto.Input(quiz.id(),"Какая аннотация обозначает сущность?",1,10));
        var correct = options.create(new AnswerOptionDto.Input(q.id(),"@Entity",true)); options.create(new AnswerOptionDto.Input(q.id(),"@Service",false));
        var q2 = questions.create(new QuestionDto.Input(quiz.id(),"Какая связь соответствует нескольким урокам одного модуля?",2,20));
        var correct2 = options.create(new AnswerOptionDto.Input(q2.id(),"OneToMany",true)); options.create(new AnswerOptionDto.Input(q2.id(),"OneToOne",false));
        enrollment.enroll(new LearningDto.Enroll(student.id(),course.id())); enrollment.enroll(new LearningDto.Enroll(second.id(),course.id()));
        var submission = homework.submit(new LearningDto.Submit(assignment.id(),student.id(),"Курс содержит модули, модуль содержит уроки: 1-M."));
        homework.grade(submission.id(),new LearningDto.Grade(teacher.id(),95,"Связи определены верно."));
        quizLearning.attempt(quiz.id(),new LearningDto.Attempt(student.id(),List.of(new LearningDto.Answer(q.id(),correct.id()),new LearningDto.Answer(q2.id(),correct2.id()))));
        activity.complete(new LearningDto.Progress(student.id(),lesson.id())); activity.review(new LearningDto.Review(student.id(),course.id(),5,"Понятные примеры."));
    }
}
