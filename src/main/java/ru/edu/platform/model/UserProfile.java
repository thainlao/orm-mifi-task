package ru.edu.platform.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity
@Table(name = "user_profiles")
public class UserProfile extends BaseEntity {
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserAccount user;
    @Column(nullable = false, length = 2000)
    private String bio;
    @Column(nullable = false, length = 200)
    private String city;
    public UserAccount getUser() { return user; }
    public void setUser(UserAccount value) { this.user = value; }
    public String getBio() { return bio; }
    public void setBio(String value) { this.bio = value; }
    public String getCity() { return city; }
    public void setCity(String value) { this.city = value; }
}
