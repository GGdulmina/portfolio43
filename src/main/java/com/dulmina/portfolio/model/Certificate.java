package com.dulmina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be 200 characters or less")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Issuer is required")
    @Size(max = 100, message = "Issuer must be 100 characters or less")
    @Column(nullable = false)
    private String issuer; // e.g., TryHackMe, Coursera, HackTheBox, Cisco

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "^(AQUIRED|PENDING)$", message = "Status must be AQUIRED or PENDING")
    @Column(nullable = false)
    private String status; // AQUIRED | PENDING

    @Pattern(regexp = "^(https?://.*)?$", message = "Verification Link must be a valid URL starting with http:// or https://")
    @Size(max = 500, message = "Verification Link must be 500 characters or less")
    @Column(name = "verification_url")
    private String verificationUrl;

    public Certificate() {
    }

    public Certificate(String title, String issuer, String status, String verificationUrl) {
        this.title = title;
        this.issuer = issuer;
        this.status = status;
        this.verificationUrl = verificationUrl;
    }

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

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVerificationUrl() {
        return verificationUrl;
    }

    public void setVerificationUrl(String verificationUrl) {
        this.verificationUrl = verificationUrl;
    }
}
