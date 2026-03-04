package com.wemanity.reviews.spring.springreviews.adapter.in.web.mapper;

import org.springframework.stereotype.Component;

import com.wemanity.reviews.spring.springreviews.adapter.in.web.dto.CreateOrderRequest;
import com.wemanity.reviews.spring.springreviews.adapter.in.web.dto.CreateOrderResponse;
import com.wemanity.reviews.spring.springreviews.application.port.in.PlaceOrderUseCase;

@Component
public class OrderWebMapper {
    public PlaceOrderUseCase.Command toCommand(CreateOrderRequest request) {
        return new PlaceOrderUseCase.Command(
            request.customerId(),
            request.productId(),
            request.quantity()
        );
    }

    public CreateOrderResponse toCreateResponse(PlaceOrderUseCase.Result result) {
        return new CreateOrderResponse(result.orderId());
    }
}
