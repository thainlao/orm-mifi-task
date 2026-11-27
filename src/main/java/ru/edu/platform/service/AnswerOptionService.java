package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class AnswerOptionService extends CrudService<AnswerOption, AnswerOptionDto.Input, AnswerOptionDto.View> {
    private final QuestionRepository refQuestion;
    public AnswerOptionService(AnswerOptionRepository repository, Lookup lookup, QuestionRepository refQuestion) {
        super(repository, lookup, AnswerOption::new, "AnswerOption");
        this.refQuestion = refQuestion;
    }
    @Override protected AnswerOptionDto.View view(AnswerOption entity) { return AnswerOptionDto.View.from(entity); }
    @Override protected void apply(AnswerOption e, AnswerOptionDto.Input input) {
        if (e.getId() != null && !e.getQuestion().getId().equals(input.questionId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setQuestion(lookup.require(refQuestion, input.questionId(), "Question"));
        e.setText(input.text());
        e.setCorrect(input.correct());
    }
}
