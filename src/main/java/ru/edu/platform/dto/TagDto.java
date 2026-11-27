package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class TagDto {
    private TagDto() { }
    public record Input(@NotBlank @Size(max = 100) String name) { }
    public record View(Long id, String name) {
        public static View from(Tag e) {
            return new View(e.getId(), e.getName());
        }
    }
}
