package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.UserProfileDto;
import ru.edu.platform.service.UserProfileService;
import java.net.URI;
@RestController
@RequestMapping("/api/profiles")
public class UserProfileController {
    private final UserProfileService service;
    public UserProfileController(UserProfileService service) { this.service = service; }
    @GetMapping
    public Page<UserProfileDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public UserProfileDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<UserProfileDto.View> create(@Valid @RequestBody UserProfileDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/profiles/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public UserProfileDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody UserProfileDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
