package com.wemanity.reviews.spring.springreviews.application.port.out;

import com.wemanity.reviews.spring.springreviews.domain.model.Order;

public interface SaveOrderPort {
    String save(Order order);
}
