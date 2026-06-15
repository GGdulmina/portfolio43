package com.dulmina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "experiences")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Role is required")
    @Size(max = 100, message = "Role must be 100 characters or less")
    @Column(nullable = false)
    private String role;

    @NotBlank(message = "Company is required")
    @Size(max = 150, message = "Company must be 150 characters or less")
    @Column(nullable = false)
    private String company;

    @NotBlank(message = "Duration is required")
    @Size(max = 50, message = "Duration must be 50 characters or less")
    @Column(nullable = false)
    private String duration; // e.g. "2019 – 2022"

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description must be 1000 characters or less")
    @Column(nullable = false, length = 1000)
    private String description;

    // Constructors
    public Experience() {
    }

    public Experience(String role, String company, String duration, String description) {
        this.role = role;
        this.company = company;
        this.duration = duration;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
