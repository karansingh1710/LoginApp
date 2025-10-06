package com.karan.dao;

import jakarta.persistence.*;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comments;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
