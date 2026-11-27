package ru.edu.platform.dto;

import jakarta.validation.constraints.*;
import ru.edu.platform.model.*;
import java.time.Instant;
import java.util.*;
public final class UserProfileDto {
    private UserProfileDto() { }
    public record Input(@NotNull @Positive Long userId, @NotBlank @Size(max = 2000) String bio, @NotBlank @Size(max = 200) String city) { }
    public record View(Long id, Long userId, String bio, String city) {
        public static View from(UserProfile e) {
            return new View(e.getId(), e.getUser().getId(), e.getBio(), e.getCity());
        }
    }
}
