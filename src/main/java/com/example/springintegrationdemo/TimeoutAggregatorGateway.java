package com.example.springintegrationdemo;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.messaging.Message;

import java.util.Collection;

@MessagingGateway
public interface TimeoutAggregatorGateway {

    @Gateway(requestChannel = "flow3.input")
    void send(Message<?> message);
}
