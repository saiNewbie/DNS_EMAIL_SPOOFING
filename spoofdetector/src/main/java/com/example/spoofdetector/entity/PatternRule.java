package com.example.spoofdetector.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pattern_rules")
public class PatternRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type; // CONTAINS, EXACT, SUFFIX, REGEX
    @Column(length = 1000)
    private String pattern;
    private boolean suspicious; // true = marks suspicious, false = whitelist
    private String description;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getPattern() { return pattern; }
    public void setPattern(String pattern) { this.pattern = pattern; }
    public boolean isSuspicious() { return suspicious; }
    public void setSuspicious(boolean suspicious) { this.suspicious = suspicious; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
