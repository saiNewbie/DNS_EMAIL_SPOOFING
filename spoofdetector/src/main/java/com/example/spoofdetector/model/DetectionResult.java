package com.example.spoofdetector.model;

public class DetectionResult {
    private String domain;
    private boolean suspicious;
    private String message;
    private String source;
    private int score;
    private String reasons;

    public DetectionResult() {}

    public DetectionResult(String domain, boolean suspicious, String message, String source) {
        this.domain = domain;
        this.suspicious = suspicious;
        this.message = message;
        this.source = source;
    }

    // getters & setters
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public boolean isSuspicious() { return suspicious; }
    public void setSuspicious(boolean suspicious) { this.suspicious = suspicious; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getReasons() { return reasons; }
    public void setReasons(String reasons) { this.reasons = reasons; }
}