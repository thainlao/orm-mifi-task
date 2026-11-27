package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.LessonDto;
import ru.edu.platform.service.LessonService;
import java.net.URI;
@RestController
@RequestMapping("/api/lessons")
public class LessonController {
    private final LessonService service;
    public LessonController(LessonService service) { this.service = service; }
    @GetMapping
    public Page<LessonDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public LessonDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<LessonDto.View> create(@Valid @RequestBody LessonDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/lessons/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public LessonDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody LessonDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
