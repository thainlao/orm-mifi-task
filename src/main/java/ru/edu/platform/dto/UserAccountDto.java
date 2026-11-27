package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class UserAccountDto {
    private UserAccountDto() { }
    public record Input(@NotBlank @Email @Size(max = 254) String email, @NotBlank @Size(max = 200) String name, @NotNull Role role) { }
    public record View(Long id, String email, String name, Role role) {
        public static View from(UserAccount e) {
            return new View(e.getId(), e.getEmail(), e.getName(), e.getRole());
        }
    }
}
