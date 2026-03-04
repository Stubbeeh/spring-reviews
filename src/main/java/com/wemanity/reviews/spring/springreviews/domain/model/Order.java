package com.wemanity.reviews.spring.springreviews.domain.model;

public class Order {
    private final String id;
    private final String customerId;
    private final String productId;
    private final int quantity;
    private final OrderStatus status;

    private Order(String id, String customerId, String productId, int quantity, OrderStatus status) {
        this.id = id;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
    }

    public static Order create(String customerId, String productId, int quantity) {
        String id = java.util.UUID.randomUUID().toString();
        return new Order(id, customerId, productId, quantity, OrderStatus.CREATED);
    }

    public String id() { return id; }
    public String customerId() { return customerId; }
    public String productId() { return productId; }
    public int quantity() { return quantity; }
    public OrderStatus status() { return status; }
}
