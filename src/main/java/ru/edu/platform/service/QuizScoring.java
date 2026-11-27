package ru.edu.platform.service;

import org.springframework.stereotype.Component;
import java.util.*;
@Component
public class QuizScoring {
    public record Item(long questionId, int points, Set<Long> validOptions, Set<Long> correctOptions) { }
    public record Choice(long questionId, long optionId) { }
    public record Result(int score, int maxScore, Map<Long, Integer> awarded) { }
    public Result score(List<Item> items, List<Choice> choices) {
        if (items.isEmpty()) { throw DomainException.invalid("Quiz has no questions"); }
        Map<Long, Item> byId = new HashMap<>();
        int maximum = 0;
        for (Item item : items) {
            if (item.validOptions().size() < 2 || item.correctOptions().size() != 1) {
                throw DomainException.conflict("Each question must have two or more options and exactly one correct option");
            }
            byId.put(item.questionId(), item); maximum += item.points();
        }
        Map<Long, Integer> awarded = new LinkedHashMap<>();
        int score = 0;
        for (Choice choice : choices) {
            Item item = byId.get(choice.questionId());
            if (item == null || !item.validOptions().contains(choice.optionId())) { throw DomainException.invalid("Answer does not belong to quiz question"); }
            if (awarded.containsKey(choice.questionId())) { throw DomainException.invalid("Duplicate answer"); }
            int points = item.correctOptions().contains(choice.optionId()) ? item.points() : 0;
            awarded.put(choice.questionId(), points); score += points;
        }
        if (awarded.size() != items.size()) { throw DomainException.invalid("Answer every question exactly once"); }
        return new Result(score, maximum, Map.copyOf(awarded));
    }
}
