package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "courses")
public class Course extends BaseEntity {
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false, length = 10000)
    private String description;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private UserAccount teacher;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "course_tags", joinColumns = @JoinColumn(name = "course_id"), inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<Tag> tags = new LinkedHashSet<>();
    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseModule> modules = new ArrayList<>();
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
    public Category getCategory() { return category; }
    public void setCategory(Category value) { this.category = value; }
    public UserAccount getTeacher() { return teacher; }
    public void setTeacher(UserAccount value) { this.teacher = value; }
    public Set<Tag> getTags() { return tags; }
    public void setTags(Set<Tag> value) { this.tags = value; }
}
