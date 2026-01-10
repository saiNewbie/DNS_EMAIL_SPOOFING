package com.example.spoofdetector.service;

import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;

@Service
public class HttpProbeService {
    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public HttpProbeResult probe(String domain) {
        HttpProbeResult res = new HttpProbeResult();
        try {
            String[] schemes = {"https://", "http://"};
            for (String s : schemes) {
                String url = s + domain;
                HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                        .timeout(Duration.ofSeconds(6))
                        .GET()
                        .build();
                HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
                res.setStatus(resp.statusCode());
                res.setFinalUrl(resp.uri().toString());
                res.setFinalHost(resp.uri().getHost());
                String body = resp.body();
                if (body != null && body.length() > 0) {
                    res.setSampleHtml(body.length() > 4000 ? body.substring(0, 4000) : body);
                }
                return res;
            }
        } catch (Exception e) {
            res.setError(true);
        }
        return res;
    }
}