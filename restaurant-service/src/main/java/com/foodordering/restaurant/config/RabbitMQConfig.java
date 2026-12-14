package com.foodordering.restaurant.config;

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
    public static final String ORDER_PAID_QUEUE = "restaurant.order.paid.queue";
    public static final String ORDER_PAID_KEY = "order.paid";
    public static final String ORDER_READY_KEY = "order.ready";

    @Bean
    public TopicExchange foodOrdersExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue orderPaidQueue() {
        return new Queue(ORDER_PAID_QUEUE, true);
    }

    @Bean
    public Binding orderPaidBinding(Queue orderPaidQueue, TopicExchange foodOrdersExchange) {
        return BindingBuilder.bind(orderPaidQueue).to(foodOrdersExchange).with(ORDER_PAID_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
