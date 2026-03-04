package com.wemanity.reviews.spring.springreviews.adapter.in.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wemanity.reviews.spring.springreviews.adapter.in.web.dto.CreateOrderRequest;
import com.wemanity.reviews.spring.springreviews.adapter.in.web.dto.CreateOrderResponse;
import com.wemanity.reviews.spring.springreviews.adapter.in.web.mapper.OrderWebMapper;
import com.wemanity.reviews.spring.springreviews.application.exception.BusinessCheckedException;
import com.wemanity.reviews.spring.springreviews.application.port.in.PlaceOrderUseCase;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final PlaceOrderUseCase placeOrderUseCase;
    private final OrderWebMapper mapper;

    public OrderController(
        PlaceOrderUseCase placeOrderUseCase,
        OrderWebMapper mapper
    ) {
        this.placeOrderUseCase = placeOrderUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> placeOrder(CreateOrderRequest request) throws BusinessCheckedException {
        var cmd = mapper.toCommand(request);
        var result = placeOrderUseCase.placeOrder(cmd);
        var response = mapper.toCreateResponse(result);

        return ResponseEntity.ok(response);
    }
}
