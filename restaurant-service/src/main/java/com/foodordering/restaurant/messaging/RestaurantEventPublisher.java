package com.foodordering.restaurant.messaging;

import com.foodordering.restaurant.config.RabbitMQConfig;
import com.foodordering.restaurant.dto.OrderReadyEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class RestaurantEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public RestaurantEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrderReady(OrderReadyEvent event) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ORDER_READY_KEY, event);
    }
}
