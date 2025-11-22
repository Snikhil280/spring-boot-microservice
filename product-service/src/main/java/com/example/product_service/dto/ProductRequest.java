package com.example.product_service.dto;

public record ProductRequest(
    String id,
    String name,
    String description,
    String skuCode,
    Double price
) {

}
