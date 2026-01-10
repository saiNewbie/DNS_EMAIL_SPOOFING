package com.example.spoofdetector.controller;

import com.example.spoofdetector.model.DetectionResult;
import com.example.spoofdetector.model.EmailRequest;
import com.example.spoofdetector.service.DetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detect")
public class DetectionController {

    @Autowired
    private DetectionService detectionService;

    @GetMapping("/hello")
    public String Hello() {
        return "Hello world";
    }

    @GetMapping("/dns")
    public DetectionResult checkDns(@RequestParam String domain) {
        return detectionService.checkDns(domain);
    }

    @PostMapping("/email")
    public DetectionResult checkEmail(@RequestBody EmailRequest request) {
        String raw = "From: "+request.getFrom()+"\nSubject: "+request.getSubject();
        if(request.getBody()!=null) raw+="\n"+request.getBody();
        return detectionService.checkEmail(raw);
    }

    @GetMapping("/history")
    public List<DetectionResult> getHistory() {
        return detectionService.getHistory();
    }
}