package com.foodordering.restaurant.messaging;

import com.foodordering.restaurant.config.RabbitMQConfig;
import com.foodordering.restaurant.dto.OrderPaidEvent;
import com.foodordering.restaurant.service.RestaurantService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private final RestaurantService restaurantService;

    public OrderEventListener(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_PAID_QUEUE)
    public void handleOrderPaidEvent(OrderPaidEvent event) {
        restaurantService.acceptPaidOrder(event);
    }
}
