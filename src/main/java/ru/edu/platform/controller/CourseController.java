package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.CourseDto;
import ru.edu.platform.service.CourseService;
import java.net.URI;
@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping
    public Page<CourseDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public CourseDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<CourseDto.View> create(@Valid @RequestBody CourseDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/courses/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public CourseDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody CourseDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
