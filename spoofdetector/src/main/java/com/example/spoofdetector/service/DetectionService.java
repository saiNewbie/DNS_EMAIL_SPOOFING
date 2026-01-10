package com.example.spoofdetector.service;

import com.example.spoofdetector.entity.DetectionEntity;
import com.example.spoofdetector.model.DetectionResult;
import com.example.spoofdetector.repository.DetectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetectionService {

    @Autowired
    private DnsService dnsService;

    @Autowired
    private DoHService dohService;

    @Autowired
    private DetectionRepository repository;

    // Use caching to avoid repeating the same DNS query too often
    @Cacheable(value = "dnsResults", key = "#domain")
    public DetectionResult checkDns(String domain) {
        // 1️⃣ DNS lookup via dnsjava
        DnsService.DnsDetails res = dnsService.lookup(domain);

        // 2️⃣ Convert DnsDetails to DetectionResult
        DetectionResult result = new DetectionResult();
        result.setDomain(domain);
        result.setSuspicious(res.ips.isEmpty());  // suspicious if no IPs returned
        result.setMessage(res.message);
        result.setSource(res.source);
        result.setScore(res.ips.isEmpty() ? 100 : 0); // simple scoring
        result.setReasons(res.message);

        // 3️⃣ Fallback: DoH if dnsjava result is suspicious
        DetectionResult doh = dohService.checkDomainViaDoH(domain);
        if (doh.isSuspicious()) {
            result = doh; // overwrite result if DoH resolved successfully
        }

        // 4️⃣ Persist to DB
        DetectionEntity entity = new DetectionEntity(
                domain,
                result.isSuspicious(),
                result.getMessage(),
                result.getSource(),
                result.getScore(),
                result.getReasons(),
                LocalDateTime.now()
        );
        repository.save(entity);

        return result;
    }

    // Retrieve history of all detections
    public List<DetectionResult> getHistory() {
        return repository.findAll().stream()
                .map(e -> {
                    DetectionResult r = new DetectionResult();
                    r.setDomain(e.getDomain());
                    r.setSuspicious(e.isSuspicious());
                    r.setMessage(e.getMessage());
                    r.setSource(e.getSource());
                    r.setScore(e.getScore());
                    r.setReasons(e.getReasons());
                    return r;
                })
                .collect(Collectors.toList());
    }

    // Simple email check
    public DetectionResult checkEmail(String rawEmail) {
        try {
            String lower = rawEmail.toLowerCase();
            int fromIdx = lower.indexOf("from:");
            String domainToCheck = "";

            if (fromIdx != -1) {
                int endOfLine = lower.indexOf('\n', fromIdx);
                if (endOfLine == -1) endOfLine = lower.length();
                String fromLine = rawEmail.substring(fromIdx + 5, endOfLine).trim();

                // crude extraction: find '@' and take tail
                int at = fromLine.indexOf('@');
                if (at != -1) {
                    domainToCheck = fromLine.substring(at + 1).replaceAll("[<> \r\n]", "");
                }
            }

            if (!domainToCheck.isBlank()) {
                return checkDns(domainToCheck);
            } else {
                DetectionResult r = new DetectionResult();
                r.setDomain("");
                r.setSuspicious(true);
                r.setMessage("Could not extract domain from email");
                r.setSource("EmailParser");
                r.setScore(50);
                r.setReasons("NoFromHeader");
                return r;
            }
        } catch (Exception e) {
            DetectionResult r = new DetectionResult();
            r.setDomain("");
            r.setSuspicious(true);
            r.setMessage("Error parsing email: " + e.getMessage());
            r.setSource("EmailParser");
            r.setScore(50);
            r.setReasons("ParseError");
            return r;
        }
    }
}