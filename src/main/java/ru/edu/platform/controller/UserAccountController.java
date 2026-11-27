package ru.edu.platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.edu.platform.dto.UserAccountDto;
import ru.edu.platform.service.UserAccountService;
import java.net.URI;
@RestController
@RequestMapping("/api/users")
public class UserAccountController {
    private final UserAccountService service;
    public UserAccountController(UserAccountService service) { this.service = service; }
    @GetMapping
    public Page<UserAccountDto.View> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { return service.list(page, size); }
    @GetMapping("/{id}")
    public UserAccountDto.View get(@PathVariable @Positive Long id) { return service.get(id); }
    @PostMapping
    public ResponseEntity<UserAccountDto.View> create(@Valid @RequestBody UserAccountDto.Input input) {
        var result = service.create(input);
        return ResponseEntity.created(URI.create("/api/users/" + result.id())).body(result);
    }
    @PutMapping("/{id}")
    public UserAccountDto.View update(@PathVariable @Positive Long id, @Valid @RequestBody UserAccountDto.Input input) { return service.update(id, input); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
