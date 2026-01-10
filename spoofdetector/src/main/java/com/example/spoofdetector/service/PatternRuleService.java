package com.example.spoofdetector.service;

import com.example.spoofdetector.entity.PatternRule;
import com.example.spoofdetector.repository.PatternRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class PatternRuleService {

    @Autowired
    private PatternRuleRepository repo;

    public List<PatternRule> listAll() { return repo.findAll(); }
    public PatternRule save(PatternRule r) { return repo.save(r); }
    public void delete(Long id) { repo.deleteById(id); }

    public PatternRule matchDomain(String domain) {
        if (domain == null) return null;
        String d = domain.toLowerCase();
        // whitelist first
        for (PatternRule r : repo.findAll()) {
            if (!r.isSuspicious() && matches(r, d)) return r;
        }
        for (PatternRule r : repo.findAll()) {
            if (r.isSuspicious() && matches(r, d)) return r;
        }
        return null;
    }

    private boolean matches(PatternRule r, String domain) {
        String type = r.getType() == null ? "CONTAINS" : r.getType().toUpperCase();
        String pat = r.getPattern() == null ? "" : r.getPattern().toLowerCase();
        switch (type) {
            case "EXACT": return domain.equals(pat);
            case "SUFFIX": return domain.endsWith(pat);
            case "REGEX": try { return Pattern.compile(r.getPattern(), Pattern.CASE_INSENSITIVE).matcher(domain).find(); } catch (Exception e) { return false; }
            default: return domain.contains(pat);
        }
    }
}