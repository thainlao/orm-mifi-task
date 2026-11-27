package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class QuestionService extends CrudService<Question, QuestionDto.Input, QuestionDto.View> {
    private final QuizRepository refQuiz;
    public QuestionService(QuestionRepository repository, Lookup lookup, QuizRepository refQuiz) {
        super(repository, lookup, Question::new, "Question");
        this.refQuiz = refQuiz;
    }
    @Override protected QuestionDto.View view(Question entity) { return QuestionDto.View.from(entity); }
    @Override protected void apply(Question e, QuestionDto.Input input) {
        if (e.getId() != null && !e.getQuiz().getId().equals(input.quizId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setQuiz(lookup.require(refQuiz, input.quizId(), "Quiz"));
        e.setPrompt(input.prompt());
        e.setPosition(input.position());
        e.setPoints(input.points());
    }
}
