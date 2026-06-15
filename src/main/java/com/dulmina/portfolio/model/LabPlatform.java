package com.dulmina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "lab_platforms")
public class LabPlatform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Platform name is required")
    @Size(max = 100, message = "Platform name must be 100 characters or less")
    @Column(nullable = false)
    private String name; // e.g. TryHackMe, HackTheBox, OverTheWire, PortSwigger

    @NotBlank(message = "Profile URL is required")
    @Pattern(regexp = "^https?://.*$", message = "Profile URL must be a valid URL starting with http:// or https://")
    @Size(max = 500, message = "Profile URL must be 500 characters or less")
    @Column(name = "profile_url", nullable = false)
    private String profileUrl;

    @NotBlank(message = "Progress/Status is required")
    @Size(max = 100, message = "Progress must be 100 characters or less")
    @Column(nullable = false)
    private String progress; // e.g. "Rank: Pro Hacker", "Rooms Completed: 45"

    @Size(max = 100, message = "Icon Class must be 100 characters or less")
    @Column(name = "icon_class")
    private String iconClass; // Optional: e.g. devicon class or custom SVG reference

    public LabPlatform() {
    }

    public LabPlatform(String name, String profileUrl, String progress, String iconClass) {
        this.name = name;
        this.profileUrl = profileUrl;
        this.progress = progress;
        this.iconClass = iconClass;
    }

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

    public String getProfileUrl() {
        return profileUrl;
    }

    public void setProfileUrl(String profileUrl) {
        this.profileUrl = profileUrl;
    }

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }
}
