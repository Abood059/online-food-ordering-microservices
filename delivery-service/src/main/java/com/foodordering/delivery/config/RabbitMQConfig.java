package com.foodordering.delivery.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "food.orders.topic";
    public static final String ORDER_READY_QUEUE = "delivery.order.ready.queue";
    public static final String ORDER_READY_KEY = "order.ready";
    public static final String ORDER_DELIVERED_KEY = "order.delivered";

    @Bean
    public TopicExchange foodOrdersExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue deliveryOrderReadyQueue() {
        return new Queue(ORDER_READY_QUEUE, true);
    }

    @Bean
    public Binding deliveryOrderReadyBinding(Queue deliveryOrderReadyQueue, TopicExchange foodOrdersExchange) {
        return BindingBuilder.bind(deliveryOrderReadyQueue).to(foodOrdersExchange).with(ORDER_READY_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
