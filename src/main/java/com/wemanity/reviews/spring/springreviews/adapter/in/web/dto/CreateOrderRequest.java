package com.wemanity.reviews.spring.springreviews.adapter.in.web.dto;

public record CreateOrderRequest(
    String customerId,
    String productId,
    int quantity
) {}
