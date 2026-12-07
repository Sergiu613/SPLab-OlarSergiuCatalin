package com.example.bar.factory;

public record NodeRequest(
        String type,
        String name,
        String address,
        Double sellingPrice,
        Double volumeMl,
        Double alcoholPercent,
        Double costPerLiter,
        String description,
        Integer durationSeconds,
        String url
) {
}
