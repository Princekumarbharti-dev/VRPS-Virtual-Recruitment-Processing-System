package com.virtusa.vrps.entity;

import javax.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private String password;
    private String role; // "HR", "TECH", "CANDIDATE"

    private String recruitmentStatus; // For candidates: "Applied", "Under Review", "Selected", "Rejected"

    public User() {}

    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        if ("CANDIDATE".equals(role)) {
            this.recruitmentStatus = "Applied";
        }
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getRecruitmentStatus() { return recruitmentStatus; }
    public void setRecruitmentStatus(String recruitmentStatus) { this.recruitmentStatus = recruitmentStatus; }

    // This makes JSP ${candidate.status} work
    public String getStatus() {
        return recruitmentStatus;
    }

    public void setStatus(String status) {
        this.recruitmentStatus = status;
    }
}
