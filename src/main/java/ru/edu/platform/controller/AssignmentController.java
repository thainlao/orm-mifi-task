package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.AssignmentDto;
import ru.edu.platform.service.AssignmentService;
import java.net.URI;
@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {
    private final AssignmentService service;
    public AssignmentController(AssignmentService service) { this.service = service; }
    @GetMapping
    public Page<AssignmentDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public AssignmentDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<AssignmentDto.View> create(@Valid @RequestBody AssignmentDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/assignments/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public AssignmentDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody AssignmentDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
