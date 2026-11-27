package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "tags")
public class Tag extends BaseEntity {
    @Column(nullable = false, length = 100, unique = true)
    private String name;
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
}
