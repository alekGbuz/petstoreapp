package com.chtrembl.petstoreapp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "order-items-reserver", url = "${petstore.service.orderitemsreserver.url}")
public interface OrderItemsReserverClient {

    @PostMapping("/api/reserveOrderItems")
    void reserveOrderItems(@RequestBody String orderJson);
}
