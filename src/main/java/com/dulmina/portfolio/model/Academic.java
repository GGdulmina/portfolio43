package com.dulmina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "academics")
public class Academic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be 200 characters or less")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description must be 1000 characters or less")
    @Column(nullable = false, length = 1000)
    private String description;

    @Size(max = 100, message = "Institution must be 100 characters or less")
    private String institution;

    @Size(max = 50, message = "Year must be 50 characters or less")
    @Column(name = "academic_year")
    private String year;

    @Size(max = 100, message = "Field must be 100 characters or less")
    private String field;

    @Size(max = 50, message = "Type must be 50 characters or less")
    private String type; // e.g. "Research Paper", "Academic Project"

    @Size(max = 300, message = "Tags must be 300 characters or less")
    private String tags; // Comma-separated tags

    @Pattern(regexp = "^(https?://.*)?$", message = "Link must be a valid URL starting with http:// or https://")
    private String link;

    // Constructors
    public Academic() {
    }

    public Academic(String title, String description, String institution, String year, String field, String type, String tags, String link) {
        this.title = title;
        this.description = description;
        this.institution = institution;
        this.year = year;
        this.field = field;
        this.type = type;
        this.tags = tags;
        this.link = link;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
