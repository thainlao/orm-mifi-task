package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.MaterialDto;
import ru.edu.platform.service.MaterialService;
import java.net.URI;
@RestController
@RequestMapping("/api/materials")
public class MaterialController {
    private final MaterialService service;
    public MaterialController(MaterialService service) { this.service = service; }
    @GetMapping
    public Page<MaterialDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public MaterialDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<MaterialDto.View> create(@Valid @RequestBody MaterialDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/materials/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public MaterialDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody MaterialDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
