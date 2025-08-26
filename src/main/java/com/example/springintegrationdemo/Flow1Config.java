package com.example.springintegrationdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.http.dsl.Http;
import org.springframework.integration.json.JsonToObjectTransformer;

@Configuration
public class Flow1Config {

    @Bean
    public IntegrationFlow httpFlow() {
        return IntegrationFlow.from(Http.inboundGateway("/flow1")
                        .requestMapping(m -> m.methods(HttpMethod.POST))
                        .requestPayloadType(String.class))
                .transform(new JsonToObjectTransformer(Sentence.class))
                .transform(Sentence.class, Sentence::getSentence)
                .split()
                .handle((payload, headers) -> {
                    System.out.println("Word: " + payload);
                    return null;
                })
                .get();
    }
}
