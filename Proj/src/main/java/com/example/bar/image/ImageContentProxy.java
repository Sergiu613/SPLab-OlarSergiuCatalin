package com.example.bar.image;

public class ImageContentProxy implements ImageContent {

    private final String url;
    private RealImageContent realImage;

    public ImageContentProxy(String url) {
        this.url = url;
    }

    private synchronized RealImageContent load() {
        if (realImage == null) {
            realImage = new RealImageContent(url);
        }
        return realImage;
    }

    @Override
    public byte[] getBytes() {
        return load().getBytes();
    }

    @Override
    public String getContentType() {
        return load().getContentType();
    }
}
