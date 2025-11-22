package com.example.product_service.dto;

public record ProductResponse(
    String id,
    String name,
    String description,
    String skuCode,
    Double price
) {

}
