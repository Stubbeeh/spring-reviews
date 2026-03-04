package com.wemanity.reviews.spring.springreviews.application.port.in;

import com.wemanity.reviews.spring.springreviews.application.exception.BusinessCheckedException;

public interface PlaceOrderUseCase {

    Result placeOrder(Command command) throws BusinessCheckedException;

    record Command(String customerId, String productId, int quantity) {}
    record Result(String orderId) {}
}
