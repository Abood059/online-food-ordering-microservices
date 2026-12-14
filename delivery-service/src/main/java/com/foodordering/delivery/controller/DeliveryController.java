package com.foodordering.delivery.controller;

import com.foodordering.delivery.dto.DriverSummaryDto;
import com.foodordering.delivery.model.DeliveryTask;
import com.foodordering.delivery.service.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @GetMapping("/deliveries")
    public List<DeliveryTask> getAllDeliveries() {
        return deliveryService.getAllDeliveries();
    }

    @GetMapping("/deliveries/{orderId}")
    public ResponseEntity<DeliveryTask> getDelivery(@PathVariable String orderId) {
        return deliveryService.getDeliveryByOrderId(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/deliveries/{orderId}/complete")
    public ResponseEntity<DeliveryTask> completeDelivery(@PathVariable String orderId) {
        return deliveryService.completeDelivery(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/drivers")
    public List<DriverSummaryDto> getDrivers() {
        return deliveryService.getAllDrivers();
    }
}
