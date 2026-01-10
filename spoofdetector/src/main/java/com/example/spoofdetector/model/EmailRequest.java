package com.example.spoofdetector.model;

public class EmailRequest {
    private String rawEmail;
    private String From;
    private String Subject;

    public String getFrom() {
        return From;
    }

    public void setFrom(String from) {
        From = from;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public String getBody() {
        return Body;
    }

    public void setBody(String body) {
        Body = body;
    }

    private String Body;


    public EmailRequest() {}
    public EmailRequest(String rawEmail) { this.rawEmail = rawEmail; }

    public String getRawEmail() { return rawEmail; }
    public void setRawEmail(String rawEmail) { this.rawEmail = rawEmail; }


}
