package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "user_accounts")
public class UserAccount extends BaseEntity {
    @Column(nullable = false, unique = true, length = 254)
    private String email;
    @Column(nullable = false, length = 200)
    private String name;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20)
    private Role role;
    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private UserProfile profile;
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public Role getRole() { return role; }
    public void setRole(Role value) { this.role = value; }
}
