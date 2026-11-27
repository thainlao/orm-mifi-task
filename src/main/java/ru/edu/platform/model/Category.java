package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "categories")
public class Category extends BaseEntity {
    @Column(nullable = false, length = 100, unique = true)
    private String name;
    @Column(nullable = false, length = 10000)
    private String description;
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
}
