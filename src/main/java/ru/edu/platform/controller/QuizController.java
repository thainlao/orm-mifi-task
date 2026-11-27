package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.QuizDto;
import ru.edu.platform.service.QuizService;
import java.net.URI;
@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
    private final QuizService service;
    public QuizController(QuizService service) { this.service = service; }
    @GetMapping
    public Page<QuizDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public QuizDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<QuizDto.View> create(@Valid @RequestBody QuizDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/quizzes/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public QuizDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody QuizDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
