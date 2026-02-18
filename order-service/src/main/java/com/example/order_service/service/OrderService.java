package com.example.order_service.service;

import com.example.order_service.api.ApiApiClient;
import com.example.order_service.dto.OrderRequest;
import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

  private final OrderRepository orderRepository;
  private final ApiApiClient inventoryClient;

  public String placeOrder(OrderRequest orderRequest) {

    var isProductInStock = inventoryClient.isInStock(orderRequest.skuCode(),
        orderRequest.quantity());
    if ((isProductInStock.getBody() != null) && isProductInStock.getBody()) {
      Order order = new Order();
      order.setOrderNumber(UUID.randomUUID().toString());
      order.setPrice(orderRequest.price().multiply(BigDecimal.valueOf(orderRequest.quantity())));
      order.setSkuCode(orderRequest.skuCode());
      order.setQuantity(orderRequest.quantity());
      orderRepository.save(order);
      return "Order Placed Successfully";
    } else {
      return "Product with SkuCode " + orderRequest.skuCode() + " is not in stock";
    }
  }
}
