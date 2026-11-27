package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class CategoryDto {
    private CategoryDto() { }
    public record Input(@NotBlank @Size(max = 100) String name, @NotBlank @Size(max = 10000) String description) { }
    public record View(Long id, String name, String description) {
        public static View from(Category e) {
            return new View(e.getId(), e.getName(), e.getDescription());
        }
    }
}
