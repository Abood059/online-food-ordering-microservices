package com.foodordering.order.messaging;

import com.foodordering.order.config.RabbitMQConfig;
import com.foodordering.order.dto.OrderDeliveredEvent;
import com.foodordering.order.dto.OrderReadyEvent;
import com.foodordering.order.service.OrderService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private final OrderService orderService;

    public OrderEventListener(OrderService orderService) {
        this.orderService = orderService;
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_READY_QUEUE)
    public void onOrderReady(OrderReadyEvent event) {
        orderService.handleOrderReady(event);
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_DELIVERED_QUEUE)
    public void onOrderDelivered(OrderDeliveredEvent event) {
        orderService.handleOrderDelivered(event);
    }
}
