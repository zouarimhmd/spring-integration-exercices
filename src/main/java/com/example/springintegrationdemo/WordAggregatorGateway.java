package com.example.springintegrationdemo;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

import java.util.Collection;

@MessagingGateway
public interface WordAggregatorGateway {

    @Gateway(requestChannel = "flow2.input")
    Collection<String> aggregateWords(String sentence);
}
