package ru.edu.platform.service;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.assertj.core.api.Assertions.*;
class QuizScoringTest {
    private final QuizScoring scoring = new QuizScoring();
    private final List<QuizScoring.Item> questions = List.of(
        new QuizScoring.Item(1,10,Set.of(11L,12L),Set.of(11L)),
        new QuizScoring.Item(2,20,Set.of(21L,22L),Set.of(21L)));
    private QuizScoring.Choice choice(long q,long a) { return new QuizScoring.Choice(q,a); }
    @Test void allCorrect() {
        var result = scoring.score(questions,List.of(choice(1,11),choice(2,21)));
        assertThat(result.score()).isEqualTo(30); assertThat(result.maxScore()).isEqualTo(30);
        assertThat(result.awarded()).containsEntry(1L,10).containsEntry(2L,20);
    }
    @Test void partialScore() { assertThat(scoring.score(questions,List.of(choice(1,12),choice(2,21))).score()).isEqualTo(20); }
    @Test void allWrong() { assertThat(scoring.score(questions,List.of(choice(1,12),choice(2,22))).score()).isZero(); }
    @Test void orderDoesNotMatter() { assertThat(scoring.score(questions,List.of(choice(2,21),choice(1,11))).score()).isEqualTo(30); }
    @Test void missingAnswer() { assertThatThrownBy(() -> scoring.score(questions,List.of(choice(1,11)))).isInstanceOf(DomainException.class).hasMessageContaining("every question"); }
    @Test void duplicateAnswer() { assertThatThrownBy(() -> scoring.score(questions,List.of(choice(1,11),choice(1,12)))).isInstanceOf(DomainException.class).hasMessageContaining("Duplicate"); }
    @Test void optionFromDifferentQuestion() { assertThatThrownBy(() -> scoring.score(questions,List.of(choice(1,21),choice(2,21)))).isInstanceOf(DomainException.class).hasMessageContaining("does not belong"); }
    @Test void unknownQuestion() { assertThatThrownBy(() -> scoring.score(questions,List.of(choice(3,11)))).isInstanceOf(DomainException.class); }
    @Test void emptyQuiz() { assertThatThrownBy(() -> scoring.score(List.of(),List.of())).isInstanceOf(DomainException.class).hasMessageContaining("no questions"); }
    @Test void quizWithoutCorrectOption() { assertThatThrownBy(() -> scoring.score(List.of(new QuizScoring.Item(1,10,Set.of(11L,12L),Set.of())),List.of(choice(1,11)))).isInstanceOf(DomainException.class).hasMessageContaining("exactly one"); }
    @Test void quizWithMultipleCorrectOptions() { assertThatThrownBy(() -> scoring.score(List.of(new QuizScoring.Item(1,10,Set.of(11L,12L),Set.of(11L,12L))),List.of(choice(1,11)))).isInstanceOf(DomainException.class); }
    @Test void quizWithSingleOption() { assertThatThrownBy(() -> scoring.score(List.of(new QuizScoring.Item(1,10,Set.of(11L),Set.of(11L))),List.of(choice(1,11)))).isInstanceOf(DomainException.class); }
}
