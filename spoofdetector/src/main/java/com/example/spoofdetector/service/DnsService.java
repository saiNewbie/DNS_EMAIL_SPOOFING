package com.example.spoofdetector.service;

import com.example.spoofdetector.model.DetectionResult;
import org.springframework.stereotype.Service;
import org.xbill.DNS.ARecord;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Record;
import org.xbill.DNS.SimpleResolver;
import org.xbill.DNS.Type;


import org.springframework.stereotype.Service;
import org.xbill.DNS.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.net.http.*;
import java.net.URI;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class DnsService {

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public static class DnsDetails {
        public List<String> ips = new ArrayList<>();
        public String message;
        public String source;
    }

    public DnsDetails lookup(String domain) {
        DnsDetails details = new DnsDetails();
        try {
            Lookup lookup = new Lookup(domain, Type.A);
            SimpleResolver resolver = new SimpleResolver("8.8.8.8");
            resolver.setTimeout(5);
            lookup.setResolver(resolver);
            Record[] records = lookup.run();
            if (lookup.getResult() == Lookup.SUCCESSFUL && records != null) {
                for (Record r : records) {
                    if (r instanceof ARecord) {
                        details.ips.add(((ARecord) r).getAddress().getHostAddress());
                    }
                }
                details.message = "Resolved via Google DNS";
                details.source = "GoogleDNS";
                if (!details.ips.isEmpty()) return details;
            }
        } catch (Exception e) {}

        try {
            String uri = "https://dns.google/resolve?name=" + URLEncoder.encode(domain, StandardCharsets.UTF_8) + "&type=A";
            HttpRequest req = HttpRequest.newBuilder(URI.create(uri)).GET().build();
            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() == 200) {
                JsonNode root = mapper.readTree(resp.body());
                if (root.has("Answer")) {
                    for (JsonNode ans : root.get("Answer")) {
                        if (ans.has("type") && ans.get("type").asInt() == 1 && ans.has("data")) {
                            details.ips.add(ans.get("data").asText());
                        }
                    }
                }
                details.message = "Resolved via DoH";
                details.source = "DoH";
                return details;
            } else {
                details.message = "DoH returned HTTP " + resp.statusCode();
                details.source = "DoH";
                return details;
            }
        } catch (Exception e) {
            details.message = "DNS lookup error: " + e.getMessage();
            details.source = "Both";
            return details;
        }
    }
}