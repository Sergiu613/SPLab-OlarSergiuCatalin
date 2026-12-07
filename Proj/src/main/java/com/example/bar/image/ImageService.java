package com.example.bar.image;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ImageService {

    private final Map<String, ImageContent> images = new ConcurrentHashMap<>();

    public ImageContent forUrl(String url) {
        return images.computeIfAbsent(url, ImageContentProxy::new);
    }
}
