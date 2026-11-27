package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;
@Service
@Transactional(readOnly = true)
public class QuizLearningService {
    private final QuizRepository quizzes;
    private final QuestionRepository questions;
    private final AnswerOptionRepository options;
    private final QuizSubmissionRepository submissions;
    private final QuizAnswerRepository answers;
    private final EnrollmentService enrollment;
    private final Lookup lookup;
    private final QuizScoring scoring;
    public QuizLearningService(QuizRepository quizzes, QuestionRepository questions, AnswerOptionRepository options, QuizSubmissionRepository submissions, QuizAnswerRepository answers, EnrollmentService enrollment, Lookup lookup, QuizScoring scoring) {
        this.quizzes = quizzes; this.questions = questions; this.options = options; this.submissions = submissions; this.answers = answers; this.enrollment = enrollment; this.lookup = lookup; this.scoring = scoring;
    }
    private List<Question> ordered(Long quizId) { return questions.findAllByQuiz_Id(quizId).stream().sorted(Comparator.comparing(Question::getPosition)).toList(); }
    public LearningDto.QuizView publicQuiz(Long quizId) {
        Quiz quiz = lookup.require(quizzes,quizId,"Quiz");
        return new LearningDto.QuizView(QuizDto.View.from(quiz),ordered(quizId).stream().map(q -> new LearningDto.PublicQuestion(q.getId(),q.getPrompt(),q.getPosition(),q.getPoints(),options.findAllByQuestion_Id(q.getId()).stream().map(o -> new LearningDto.PublicOption(o.getId(),o.getText())).toList())).toList());
    }
    @Transactional
    public LearningDto.AttemptView attempt(Long quizId, LearningDto.Attempt input) {
        Quiz quiz = lookup.require(quizzes,quizId,"Quiz");
        UserAccount student = enrollment.requireEnrolled(input.studentId(),quiz.getLesson().getModule().getCourse().getId());
        List<Question> qs = ordered(quizId); Map<Long,Question> byQuestion = new HashMap<>(); Map<Long,AnswerOption> byOption = new HashMap<>();
        List<QuizScoring.Item> items = new ArrayList<>();
        for (Question q : qs) {
            byQuestion.put(q.getId(),q); List<AnswerOption> opts = options.findAllByQuestion_Id(q.getId());
            opts.forEach(o -> byOption.put(o.getId(),o));
            items.add(new QuizScoring.Item(q.getId(),q.getPoints(),opts.stream().map(AnswerOption::getId).collect(Collectors.toSet()),opts.stream().filter(AnswerOption::getCorrect).map(AnswerOption::getId).collect(Collectors.toSet())));
        }
        var result = scoring.score(items,input.answers().stream().map(a -> new QuizScoring.Choice(a.questionId(),a.optionId())).toList());
        QuizSubmission s = new QuizSubmission(); s.setQuiz(quiz); s.setStudent(student); s.setSubmittedAt(Instant.now()); s.setScore(result.score()); s.setMaxScore(result.maxScore());
        submissions.saveAndFlush(s);
        List<QuizAnswerDto.View> views = new ArrayList<>();
        for (var choice : input.answers()) {
            QuizAnswer a = new QuizAnswer(); a.setSubmission(s); a.setQuestion(byQuestion.get(choice.questionId())); a.setOption(byOption.get(choice.optionId())); a.setAwardedPoints(result.awarded().get(choice.questionId()));
            views.add(QuizAnswerDto.View.from(answers.save(a)));
        }
        answers.flush(); return new LearningDto.AttemptView(QuizSubmissionDto.View.from(s),views);
    }
    public LearningDto.AttemptView get(Long id) { return new LearningDto.AttemptView(QuizSubmissionDto.View.from(lookup.require(submissions,id,"QuizSubmission")),answers.findAllBySubmission_Id(id).stream().map(QuizAnswerDto.View::from).toList()); }
    public List<QuizSubmissionDto.View> list(Long quizId, Long studentId) {
        List<QuizSubmission> values = quizId == null ? (studentId == null ? submissions.findAll() : submissions.findAllByStudent_Id(studentId)) : submissions.findAllByQuiz_Id(quizId);
        return values.stream().filter(s -> studentId == null || studentId.equals(s.getStudent().getId())).map(QuizSubmissionDto.View::from).toList();
    }
    @Transactional public void delete(Long id) { submissions.delete(lookup.require(submissions,id,"QuizSubmission")); submissions.flush(); }
}
