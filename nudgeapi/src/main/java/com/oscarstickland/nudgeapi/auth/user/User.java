package com.oscarstickland.nudgeapi.auth.user;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "google_sub", nullable = false, unique = true)
    private String googleSub;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String name;

    @Column(name = "picture_url")
    private String pictureUrl;

    @Column(name = "created_at", nullable = false, updatable = true)
    private Instant createdAt = Instant.now();

    @Column(name = "last_login")
    private Instant lastLogin;

    public long getId() { return this.id; }
    public String getGoogleSub() { return this.googleSub; }
    public String getEmail() {  return this.email; }
    public String getName() { return this.name; }
    public String getPictureUrl() { return this.pictureUrl; }
    public Instant getCreatedAt() { return this.createdAt; }
    public Instant getLastLogin() { return this.lastLogin; }
}
