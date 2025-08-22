package com.sistema.pedidos.controller;

import com.sistema.pedidos.configs.MessagingConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/config")
public class RabbitConfig {
    @Value("${spring.rabbitmq.host}")
    private String host;
    @Value("${spring.rabbitmq.port}")
    private String port;
    @Value("${spring.rabbitmq.username}")
    private String username;
    @Value("${spring.rabbitmq.password}")
    private String password;

    @GetMapping("/rabbit")
    public Map<String, String> getRabbitConfig(){
        Map<String, String> configs = Map.of(
                "queue", MessagingConfig.QUEUE,
                "exchange", MessagingConfig.EXCHANGE,
                "routing-key", MessagingConfig.ROUTING_KEY,
                "host", host,
                "port", port,
                "username", username,
                "password", password
        );
        return configs;
    }
}
