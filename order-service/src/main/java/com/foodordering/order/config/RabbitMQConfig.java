package com.foodordering.order.config;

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
    public static final String ORDER_PAID_KEY = "order.paid";
    public static final String ORDER_READY_KEY = "order.ready";
    public static final String ORDER_DELIVERED_KEY = "order.delivered";
    public static final String ORDER_READY_QUEUE = "order.order.ready.queue";
    public static final String ORDER_DELIVERED_QUEUE = "order.order.delivered.queue";

    @Bean
    public TopicExchange foodOrdersExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue orderReadyQueue() {
        return new Queue(ORDER_READY_QUEUE, true);
    }

    @Bean
    public Queue orderDeliveredQueue() {
        return new Queue(ORDER_DELIVERED_QUEUE, true);
    }

    @Bean
    public Binding orderReadyBinding(Queue orderReadyQueue, TopicExchange foodOrdersExchange) {
        return BindingBuilder.bind(orderReadyQueue).to(foodOrdersExchange).with(ORDER_READY_KEY);
    }

    @Bean
    public Binding orderDeliveredBinding(Queue orderDeliveredQueue, TopicExchange foodOrdersExchange) {
        return BindingBuilder.bind(orderDeliveredQueue).to(foodOrdersExchange).with(ORDER_DELIVERED_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
