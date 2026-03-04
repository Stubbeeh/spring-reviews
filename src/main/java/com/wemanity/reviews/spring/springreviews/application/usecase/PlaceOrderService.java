package com.wemanity.reviews.spring.springreviews.application.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wemanity.reviews.spring.springreviews.application.exception.BusinessCheckedException;
import com.wemanity.reviews.spring.springreviews.application.port.in.PlaceOrderUseCase;
import com.wemanity.reviews.spring.springreviews.application.port.out.SaveOrderPort;
import com.wemanity.reviews.spring.springreviews.domain.model.Order;

@Service
public class PlaceOrderService implements PlaceOrderUseCase {

    private final SaveOrderPort saveOrderPort;

    public PlaceOrderService(SaveOrderPort saveOrderPort) {
        this.saveOrderPort = saveOrderPort;
    }

    @Override
    @Transactional
    public Result placeOrder(Command cmd) throws BusinessCheckedException {
    validate(cmd);
    var order = toOrder(cmd);
    var orderId = doPlaceOrder(order);
    return new Result(orderId);
  }


  private void validate(Command cmd) {
    if (cmd.quantity() <= 0) throw new IllegalArgumentException("qty");
  }

  private Order toOrder(Command cmd) {
    return Order.create(cmd.customerId(), cmd.productId(), cmd.quantity());
  }

  @Transactional
  public String doPlaceOrder(Order order) throws BusinessCheckedException {
    var orderId = saveOrderPort.save(order);
    if (orderId == null) throw new BusinessCheckedException("fail");
    return orderId;
  }
}
