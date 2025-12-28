package com.example.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// read client name from property or env var; fallback to "inventory-service"
@FeignClient(name = "${INVENTORY_SERVICE_NAME:inventory-service}")
public interface InventoryClient {

  @GetMapping("/api/inventory")
  boolean isInStock(@RequestParam String skuCode, @RequestParam Integer quantity);

}
