package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.AnswerOptionDto;
import ru.edu.platform.service.AnswerOptionService;
import java.net.URI;
@RestController
@RequestMapping("/api/options")
public class AnswerOptionController {
    private final AnswerOptionService service;
    public AnswerOptionController(AnswerOptionService service) { this.service = service; }
    @GetMapping
    public Page<AnswerOptionDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public AnswerOptionDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<AnswerOptionDto.View> create(@Valid @RequestBody AnswerOptionDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/options/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public AnswerOptionDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody AnswerOptionDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
