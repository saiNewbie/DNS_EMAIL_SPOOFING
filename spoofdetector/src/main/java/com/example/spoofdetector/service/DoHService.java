package com.example.spoofdetector.service;

import com.example.spoofdetector.model.DetectionResult;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class DoHService {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DetectionResult checkDomainViaDoH(String domain) {
        try {
            String uri = "https://dns.google/resolve?name=" + URLEncoder.encode(domain, StandardCharsets.UTF_8) + "&type=A";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return new DetectionResult(domain, true, "DoH query failed with HTTP " + response.statusCode(), "DoH");
            }

            JsonNode root = objectMapper.readTree(response.body());
            if (root.has("Answer")) {
                StringBuilder sb = new StringBuilder();
                for (JsonNode ans : root.get("Answer")) {
                    if (ans.has("type") && ans.get("type").asInt() == 1 && ans.has("data")) {
                        sb.append(ans.get("data").asText()).append(" ");
                    }
                }
                if (sb.length() > 0) {
                    return new DetectionResult(domain, false, "Resolved IPs (DoH): " + sb.toString().trim(), "DoH");
                }
            }

            return new DetectionResult(domain, true, "No A records found via DoH", "DoH");
        } catch (Exception e) {
            return new DetectionResult(domain, true, "Error contacting Google DoH: " + e.getMessage(), "DoH");
        }
    }
}
