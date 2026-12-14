package com.foodordering.delivery.messaging;

import com.foodordering.delivery.config.RabbitMQConfig;
import com.foodordering.delivery.dto.OrderDeliveredEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class DeliveryEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public DeliveryEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrderDelivered(OrderDeliveredEvent event) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ORDER_DELIVERED_KEY, event);
    }
}
