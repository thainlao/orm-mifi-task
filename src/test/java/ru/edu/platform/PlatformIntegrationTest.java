package ru.edu.platform;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.edu.platform.dto.*;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.service.*;
import java.util.*;
import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Testcontainers
class PlatformIntegrationTest {
    @Container static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine");
    @DynamicPropertySource static void database(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url",POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username",POSTGRES::getUsername);
        registry.add("spring.datasource.password",POSTGRES::getPassword);
    }
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Autowired UserAccountService users;
    @Autowired CategoryService categories;
    @Autowired TagService tags;
    @Autowired CourseService courses;
    @Autowired CourseModuleService modules;
    @Autowired LessonService lessons;
    @Autowired MaterialService materials;
    @Autowired AssignmentService assignments;
    @Autowired QuizService quizzes;
    @Autowired QuestionService questions;
    @Autowired AnswerOptionService options;
    @Autowired EnrollmentService enrollment;
    @Autowired CourseRepository courseRepository;
    @Autowired LessonRepository lessonRepository;
    @Autowired CourseModuleRepository moduleRepository;
    @Autowired EnrollmentRepository enrollmentRepository;
    @Autowired QuizSubmissionRepository quizSubmissionRepository;
    @Autowired QuizAnswerRepository quizAnswerRepository;
    @Autowired UserProfileRepository profileRepository;
    @Autowired UserAccountRepository userRepository;
    private String suffix;
    private Long teacher, student, category, tag, course, module, lesson, assignment, quiz, question, right, wrong;
    @BeforeEach void fixture() {
        suffix = UUID.randomUUID().toString();
        teacher = users.create(new UserAccountDto.Input("t"+suffix+"@example.test","Teacher",Role.TEACHER)).id();
        student = users.create(new UserAccountDto.Input("s"+suffix+"@example.test","Student",Role.STUDENT)).id();
        category = categories.create(new CategoryDto.Input("Category "+suffix,"Description")).id();
        tag = tags.create(new TagDto.Input("Tag "+suffix)).id();
        course = courses.create(new CourseDto.Input("Course","Description",category,teacher,Set.of(tag))).id();
        module = modules.create(new CourseModuleDto.Input(course,"Module",1)).id();
        lesson = lessons.create(new LessonDto.Input(module,"Lesson","Content",1)).id();
        assignment = assignments.create(new AssignmentDto.Input(lesson,"Homework","Task",100)).id();
        quiz = quizzes.create(new QuizDto.Input(lesson,"Quiz","Description")).id();
        question = questions.create(new QuestionDto.Input(quiz,"Question?",1,10)).id();
        right = options.create(new AnswerOptionDto.Input(question,"Right",true)).id();
        wrong = options.create(new AnswerOptionDto.Input(question,"Wrong",false)).id();
    }
    private ResultActions postJson(String path,Object value) throws Exception { return mvc.perform(post("/api/"+path).contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(value))); }
    private ResultActions putJson(String path,Object value) throws Exception { return mvc.perform(put("/api/"+path).contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(value))); }
    private JsonNode body(ResultActions result) throws Exception { return mapper.readTree(result.andReturn().getResponse().getContentAsString()); }
    private long create(String path,Object value) throws Exception { return body(postJson(path,value).andExpect(status().isCreated()).andExpect(header().exists("Location"))).get("id").asLong(); }
    private void crud(String path,Object initial,Object changed,String field,Object expected) throws Exception {
        long id = create(path,initial);
        mvc.perform(get("/api/"+path+"/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value((int)id));
        putJson(path+"/"+id,changed).andExpect(status().isOk()).andExpect(jsonPath("$."+field).value(expected));
        mvc.perform(get("/api/"+path)).andExpect(status().isOk()).andExpect(jsonPath("$.content").isArray());
        mvc.perform(delete("/api/"+path+"/"+id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/"+path+"/"+id)).andExpect(status().isNotFound());
    }
    @Test void userCrud() throws Exception { crud("users",new UserAccountDto.Input("extra"+suffix+"@example.test","New",Role.STUDENT),new UserAccountDto.Input("extra"+suffix+"@example.test","Updated",Role.STUDENT),"name","Updated"); }
    @Test void profileCrudAndOneToOneConstraint() throws Exception {
        crud("profiles",new UserProfileDto.Input(student,"Bio","City"),new UserProfileDto.Input(student,"Updated","City"),"bio","Updated");
        create("profiles",new UserProfileDto.Input(student,"Bio","City"));
        postJson("profiles",new UserProfileDto.Input(student,"Other","City")).andExpect(status().isConflict());
    }
    @Test void categoryCrud() throws Exception { crud("categories",new CategoryDto.Input("C"+suffix,"Initial"),new CategoryDto.Input("C"+suffix,"Updated"),"description","Updated"); }
    @Test void tagCrud() throws Exception { crud("tags",new TagDto.Input("A"+suffix),new TagDto.Input("B"+suffix),"name","B"+suffix); }
    @Test void courseCrudAndManyToMany() throws Exception {
        crud("courses",new CourseDto.Input("New","Description",category,teacher,Set.of(tag)),new CourseDto.Input("Updated","Description",category,teacher,Set.of()),"title","Updated");
        assertThat(courses.get(course).tagIds()).containsExactly(tag);
        courses.update(course,new CourseDto.Input("Course","Description",category,teacher,Set.of()));
        assertThat(courses.get(course).tagIds()).isEmpty();
    }
    @Test void moduleCrud() throws Exception { crud("modules",new CourseModuleDto.Input(course,"New",2),new CourseModuleDto.Input(course,"Updated",2),"title","Updated"); }
    @Test void lessonCrud() throws Exception { crud("lessons",new LessonDto.Input(module,"New","Body",2),new LessonDto.Input(module,"Updated","Body",2),"title","Updated"); }
    @Test void materialCrud() throws Exception { crud("materials",new MaterialDto.Input(lesson,"New","https://example.test/a"),new MaterialDto.Input(lesson,"Updated","https://example.test/b"),"title","Updated"); }
    @Test void assignmentCrud() throws Exception { crud("assignments",new AssignmentDto.Input(lesson,"New","Task",20),new AssignmentDto.Input(lesson,"Updated","Task",20),"title","Updated"); }
    @Test void quizCrud() throws Exception { crud("quizzes",new QuizDto.Input(lesson,"New","Task"),new QuizDto.Input(lesson,"Updated","Task"),"title","Updated"); }
    @Test void questionCrud() throws Exception { crud("questions",new QuestionDto.Input(quiz,"New?",2,10),new QuestionDto.Input(quiz,"Updated?",2,10),"prompt","Updated?"); }
    @Test void optionCrud() throws Exception { crud("options",new AnswerOptionDto.Input(question,"New",false),new AnswerOptionDto.Input(question,"Updated",false),"text","Updated"); }
    @Test void courseTreeLoadsWithClosedSession() throws Exception {
        materials.create(new MaterialDto.Input(lesson,"Material","https://example.test"));
        mvc.perform(get("/api/courses/"+course+"/tree")).andExpect(status().isOk()).andExpect(jsonPath("$.teacher.id").value(teacher.intValue())).andExpect(jsonPath("$.modules[0].lessons[0].lesson.id").value(lesson.intValue())).andExpect(jsonPath("$.modules[0].lessons[0].materials[0].title").value("Material"));
    }
    @Test void cascadeDeleteCourseContent() throws Exception {
        mvc.perform(delete("/api/courses/"+course)).andExpect(status().isNoContent());
        assertThat(courseRepository.existsById(course)).isFalse(); assertThat(moduleRepository.existsById(module)).isFalse(); assertThat(lessonRepository.existsById(lesson)).isFalse();
        assertThat(courses.list(0,100).getContent()).noneMatch(c -> c.id().equals(course));
    }
    @Test void referencedCategoryCannotBeDeleted() throws Exception { mvc.perform(delete("/api/categories/"+category)).andExpect(status().isConflict()); assertThat(categories.get(category).id()).isEqualTo(category); }
    @Test void invalidInputAndNotFound() throws Exception {
        postJson("users",Map.of("email","bad","name","","role","STUDENT")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fields.email").exists());
        mvc.perform(get("/api/courses/999999999")).andExpect(status().isNotFound());
        mvc.perform(get("/api/courses?size=0")).andExpect(status().isBadRequest());
        mvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content("{" )).andExpect(status().isBadRequest());
    }
    @Test void teacherMustHaveTeacherRole() throws Exception { postJson("courses",new CourseDto.Input("Invalid","Description",category,student,Set.of())).andExpect(status().isBadRequest()); }
    @Test void duplicateEmailAndModulePosition() throws Exception {
        postJson("users",new UserAccountDto.Input("T"+suffix+"@example.test","Duplicate",Role.TEACHER)).andExpect(status().isConflict());
        postJson("modules",new CourseModuleDto.Input(course,"Duplicate",1)).andExpect(status().isConflict());
    }
    @Test void enrollListAndUnenroll() throws Exception {
        long id = create("enrollments",new LearningDto.Enroll(student,course));
        postJson("enrollments",new LearningDto.Enroll(student,course)).andExpect(status().isConflict());
        postJson("enrollments",new LearningDto.Enroll(teacher,course)).andExpect(status().isBadRequest());
        mvc.perform(get("/api/users/"+student+"/courses")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(course.intValue()));
        mvc.perform(get("/api/courses/"+course+"/students")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(student.intValue()));
        mvc.perform(delete("/api/enrollments/"+id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/users/"+student+"/courses")).andExpect(jsonPath("$").isEmpty());
    }
    @Test void duplicateEnrollmentAlsoRejectedByDatabase() {
        enrollment.enroll(new LearningDto.Enroll(student,course));
        Enrollment duplicate = new Enrollment(); duplicate.setStudent(userRepository.getReferenceById(student)); duplicate.setCourse(courseRepository.getReferenceById(course)); duplicate.setEnrolledAt(java.time.Instant.now());
        assertThatThrownBy(() -> enrollmentRepository.saveAndFlush(duplicate)).isInstanceOf(org.springframework.dao.DataIntegrityViolationException.class);
    }
    @Test void submissionRequiresEnrollment() throws Exception { postJson("submissions",new LearningDto.Submit(assignment,student,"Solution")).andExpect(status().isForbidden()); }
    @Test void submitGradeAndRejectDuplicate() throws Exception {
        enrollment.enroll(new LearningDto.Enroll(student,course));
        long id = create("submissions",new LearningDto.Submit(assignment,student,"Solution"));
        postJson("submissions",new LearningDto.Submit(assignment,student,"Duplicate")).andExpect(status().isConflict());
        putJson("submissions/"+id+"/grade",new LearningDto.Grade(student,90,"Invalid teacher")).andExpect(status().isForbidden());
        putJson("submissions/"+id+"/grade",new LearningDto.Grade(teacher,101,"Invalid score")).andExpect(status().isBadRequest());
        putJson("submissions/"+id+"/grade",new LearningDto.Grade(teacher,90,"Good")).andExpect(status().isOk()).andExpect(jsonPath("$.score").value(90));
        mvc.perform(get("/api/submissions?assignmentId="+assignment+"&studentId="+student)).andExpect(status().isOk()).andExpect(jsonPath("$[0].feedback").value("Good"));
        mvc.perform(delete("/api/submissions/"+id)).andExpect(status().isNoContent());
    }
    @Test void quizPublicViewHidesCorrectAnswer() throws Exception { mvc.perform(get("/api/quizzes/"+quiz+"/take")).andExpect(status().isOk()).andExpect(jsonPath("$.questions[0].options[0].correct").doesNotExist()); }
    @Test void quizAttemptPersistsAnswersAndScore() throws Exception {
        enrollment.enroll(new LearningDto.Enroll(student,course));
        var response = body(postJson("quizzes/"+quiz+"/attempts",new LearningDto.Attempt(student,List.of(new LearningDto.Answer(question,right)))).andExpect(status().isCreated()).andExpect(jsonPath("$.result.score").value(10)).andExpect(jsonPath("$.result.maxScore").value(10)));
        long id = response.get("result").get("id").asLong();
        mvc.perform(get("/api/quiz-submissions/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.answers[0].optionId").value(right.intValue()));
        assertThat(quizAnswerRepository.findAllBySubmission_Id(id)).hasSize(1);
        mvc.perform(get("/api/quiz-submissions?studentId="+student)).andExpect(status().isOk()).andExpect(jsonPath("$[0].score").value(10));
        mvc.perform(delete("/api/quiz-submissions/"+id)).andExpect(status().isNoContent());
        assertThat(quizAnswerRepository.findAllBySubmission_Id(id)).isEmpty();
    }
    @Test void invalidQuizAttemptIsNotPersisted() throws Exception {
        enrollment.enroll(new LearningDto.Enroll(student,course));
        long other = questions.create(new QuestionDto.Input(quiz,"Other?",2,10)).id();
        long otherOption = options.create(new AnswerOptionDto.Input(other,"Yes",true)).id(); options.create(new AnswerOptionDto.Input(other,"No",false));
        postJson("quizzes/"+quiz+"/attempts",new LearningDto.Attempt(student,List.of(new LearningDto.Answer(question,otherOption),new LearningDto.Answer(other,otherOption)))).andExpect(status().isBadRequest());
        assertThat(quizSubmissionRepository.findAllByStudent_Id(student)).isEmpty();
    }
    @Test void progressAndReviewLifecycle() throws Exception {
        enrollment.enroll(new LearningDto.Enroll(student,course));
        long p = create("progress",new LearningDto.Progress(student,lesson));
        postJson("progress",new LearningDto.Progress(student,lesson)).andExpect(status().isConflict());
        mvc.perform(get("/api/progress?studentId="+student)).andExpect(jsonPath("$[0].lessonId").value(lesson.intValue()));
        mvc.perform(delete("/api/progress/"+p)).andExpect(status().isNoContent());
        long r = create("reviews",new LearningDto.Review(student,course,5,"Good"));
        putJson("reviews/"+r,new LearningDto.ReviewEdit(4,"Updated")).andExpect(status().isOk()).andExpect(jsonPath("$.rating").value(4));
        postJson("reviews",new LearningDto.Review(student,course,5,"Duplicate")).andExpect(status().isConflict());
        mvc.perform(delete("/api/reviews/"+r)).andExpect(status().isNoContent());
    }
}
