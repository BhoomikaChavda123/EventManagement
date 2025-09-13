package com.example.EventManagement.Model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    private static final long serialVersionUID = 1L;

    public enum Role {
        ROLE_USER,
        ROLE_ORGANIZER,
        ROLE_ADMIN
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String email;
    private boolean enabled = true;

    // Events created by this user (if user is an organizer)
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-events")
    private List<Event> events = new ArrayList<>();

    // Events booked by this user (many-to-many via EventBooking)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-bookings")
    private List<EventBooking> bookings = new ArrayList<>();

    // --- Constructors ---
    public User() {}

    public User(String username, String password, Role role, String email, boolean enabled) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
        this.enabled = enabled;
    }

    public User(String username, String password, Role role, String email, boolean enabled, List<Event> events) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
        this.enabled = enabled;
        this.events = events;
    }

    // --- UserDetails interface methods ---
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> role.name());
    }

    @Override 
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return username; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return enabled; }

    // --- Getters and setters ---
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }

    public void setRole(Role role) { this.role = role; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public List<Event> getEvents() { return events; }

    public void setEvents(List<Event> events) { this.events = events; }

    public List<EventBooking> getBookings() { return bookings; }

    public void setBookings(List<EventBooking> bookings) { this.bookings = bookings; }
}
