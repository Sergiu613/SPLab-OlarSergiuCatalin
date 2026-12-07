package com.example.bar.image;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RealImageContent implements ImageContent {

    private static final Logger log = LoggerFactory.getLogger(RealImageContent.class);
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    private final byte[] bytes;
    private final String contentType;

    public RealImageContent(String url) {
        log.info("Se incarca imaginea {}", url);
        if (url.startsWith("http://") || url.startsWith("https://")) {
            this.bytes = downloadRemote(url);
        } else if (url.startsWith("/images/") && !url.contains("..")) {
            this.bytes = readLocal(url);
        } else {
            throw new ImageNotAvailableException("Url invalid pentru imagine: " + url);
        }
        this.contentType = guessContentType(url);
    }

    private byte[] downloadRemote(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(10))
                    .GET()
                    .build();
            HttpResponse<byte[]> response = HTTP.send(request, HttpResponse.BodyHandlers.ofByteArray());
            if (response.statusCode() != 200) {
                throw new ImageNotAvailableException("Imaginea nu a putut fi descarcata: " + url);
            }
            return response.body();
        } catch (IOException | IllegalArgumentException e) {
            throw new ImageNotAvailableException("Imaginea nu a putut fi descarcata: " + url);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ImageNotAvailableException("Descarcarea imaginii a fost intrerupta: " + url);
        }
    }

    private byte[] readLocal(String url) {
        ClassPathResource resource = new ClassPathResource("static" + url);
        if (!resource.exists()) {
            throw new ImageNotAvailableException("Imaginea nu exista: " + url);
        }
        try (InputStream in = resource.getInputStream()) {
            return in.readAllBytes();
        } catch (IOException e) {
            throw new ImageNotAvailableException("Imaginea nu a putut fi citita: " + url);
        }
    }

    private String guessContentType(String url) {
        if (url.toLowerCase().endsWith(".svg")) {
            return "image/svg+xml";
        }
        String guessed = URLConnection.guessContentTypeFromName(url);
        return guessed != null ? guessed : "application/octet-stream";
    }

    @Override
    public byte[] getBytes() {
        return bytes;
    }

    @Override
    public String getContentType() {
        return contentType;
    }
}
