package com.example.spoofdetector.service;

import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;

public class HttpProbeResult {
    private boolean error;
    private String finalUrl;
    private String finalHost;
    private String sampleHtml;
    private int status;

    // getters & setters
    public boolean isError() { return error; }
    public void setError(boolean error) { this.error = error; }
    public String getFinalUrl() { return finalUrl; }
    public void setFinalUrl(String finalUrl) { this.finalUrl = finalUrl; }
    public String getFinalHost() { return finalHost; }
    public void setFinalHost(String finalHost) { this.finalHost = finalHost; }
    public String getSampleHtml() { return sampleHtml; }
    public void setSampleHtml(String sampleHtml) { this.sampleHtml = sampleHtml; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}