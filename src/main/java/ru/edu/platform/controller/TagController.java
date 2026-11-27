package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.TagDto;
import ru.edu.platform.service.TagService;
import java.net.URI;
@RestController
@RequestMapping("/api/tags")
public class TagController {
    private final TagService service;
    public TagController(TagService service) { this.service = service; }
    @GetMapping
    public Page<TagDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public TagDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<TagDto.View> create(@Valid @RequestBody TagDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/tags/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public TagDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody TagDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
