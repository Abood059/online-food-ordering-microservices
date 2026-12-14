package com.foodordering.delivery.messaging;

import com.foodordering.delivery.config.RabbitMQConfig;
import com.foodordering.delivery.dto.OrderReadyEvent;
import com.foodordering.delivery.service.DeliveryService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeliveryEventListener {

    private final DeliveryService deliveryService;

    public DeliveryEventListener(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_READY_QUEUE)
    public void handleOrderReadyEvent(OrderReadyEvent event) {
        deliveryService.assignDriverForReadyOrder(event);
    }
}
