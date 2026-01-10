package com.example.spoofdetector.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "detection_history")
public class DetectionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String domain;
    private boolean suspicious;

    @Column(length = 2000)
    private String message;

    private String source;

    private int score;

    @Column(length = 4000)
    private String reasons;

    private LocalDateTime checkedAt;

    public DetectionEntity() {}

    public DetectionEntity(String domain, boolean suspicious, String message, String source, int score, String reasons, LocalDateTime checkedAt) {
        this.domain = domain;
        this.suspicious = suspicious;
        this.message = message;
        this.source = source;
        this.score = score;
        this.reasons = reasons;
        this.checkedAt = checkedAt;
    }

    // getters & setters
    public Long getId() { return id; }
    public String getDomain() { return domain; }
    public boolean isSuspicious() { return suspicious; }
    public String getMessage() { return message; }
    public String getSource() { return source; }
    public int getScore() { return score; }
    public String getReasons() { return reasons; }
    public LocalDateTime getCheckedAt() { return checkedAt; }

    public void setDomain(String domain) { this.domain = domain; }
    public void setSuspicious(boolean suspicious) { this.suspicious = suspicious; }
    public void setMessage(String message) { this.message = message; }
    public void setSource(String source) { this.source = source; }
    public void setScore(int score) { this.score = score; }
    public void setReasons(String reasons) { this.reasons = reasons; }
    public void setCheckedAt(LocalDateTime checkedAt) { this.checkedAt = checkedAt; }
}