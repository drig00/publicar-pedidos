package com.sistema.pedidos.controller;

import com.sistema.pedidos.configs.IdGenerator;
import com.sistema.pedidos.configs.MessagingConfig;
import com.sistema.pedidos.entities.Pedido;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/pedidos")
public class PublicadorPedido {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private IdGenerator idGenerator;

    @PostMapping()
    public String postar_pedido(@RequestBody Pedido pedido){
        pedido.setId("N- "+idGenerator.getNextId());
        rabbitTemplate.convertAndSend(MessagingConfig.EXCHANGE, MessagingConfig.ROUTING_KEY, pedido);
        return "pedido registrado";
    }


}
