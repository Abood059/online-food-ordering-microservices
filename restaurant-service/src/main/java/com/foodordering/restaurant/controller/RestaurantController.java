package com.foodordering.restaurant.controller;

import com.foodordering.restaurant.dto.ValidateItemsRequest;
import com.foodordering.restaurant.dto.ValidateItemsResponse;
import com.foodordering.restaurant.model.KitchenOrder;
import com.foodordering.restaurant.model.MenuItem;
import com.foodordering.restaurant.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping("/restaurants/{restaurantId}/validate-items")
    public ResponseEntity<ValidateItemsResponse> validateItems(
            @PathVariable String restaurantId,
            @RequestBody ValidateItemsRequest request) {
        ValidateItemsResponse response = restaurantService.validateItems(restaurantId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/restaurants/{restaurantId}/menu")
    public List<MenuItem> getMenu(@PathVariable String restaurantId) {
        return restaurantService.getMenuByRestaurant(restaurantId);
    }

    @GetMapping("/kitchen-orders")
    public List<KitchenOrder> getKitchenOrders() {
        return restaurantService.getAllKitchenOrders();
    }

    @PostMapping("/kitchen-orders/{orderId}/ready")
    public ResponseEntity<KitchenOrder> markOrderReady(@PathVariable String orderId) {
        return restaurantService.markOrderReady(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
