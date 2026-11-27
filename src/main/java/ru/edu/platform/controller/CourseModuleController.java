package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.CourseModuleDto;
import ru.edu.platform.service.CourseModuleService;
import java.net.URI;
@RestController
@RequestMapping("/api/modules")
public class CourseModuleController {
    private final CourseModuleService service;
    public CourseModuleController(CourseModuleService service) { this.service = service; }
    @GetMapping
    public Page<CourseModuleDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public CourseModuleDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<CourseModuleDto.View> create(@Valid @RequestBody CourseModuleDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/modules/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public CourseModuleDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody CourseModuleDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
