package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.QuestionDto;
import ru.edu.platform.service.QuestionService;
import java.net.URI;
@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionService service;
    public QuestionController(QuestionService service) { this.service = service; }
    @GetMapping
    public Page<QuestionDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public QuestionDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<QuestionDto.View> create(@Valid @RequestBody QuestionDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/questions/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public QuestionDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody QuestionDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
