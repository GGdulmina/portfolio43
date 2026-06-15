package com.dulmina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must be 50 characters or less")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    @Size(max = 50, message = "Category must be 50 characters or less")
    @Column(nullable = false)
    private String category; // e.g. "LINUX & SYSTEMS", "CYBERSECURITY", "TOOLS & PLATFORMS", "PROGRAMMING & AUTOMATION"

    @Size(max = 100, message = "Icon Class must be 100 characters or less")
    private String iconClass; // e.g. "devicon-linux-plain"

    // Constructors
    public Skill() {
    }

    public Skill(String name, String category, String iconClass) {
        this.name = name;
        this.category = category;
        this.iconClass = iconClass;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }
}
