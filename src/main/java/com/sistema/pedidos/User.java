package com.sistema.pedidos;

import com.sistema.pedidos.configs.MessagingConfig;
import com.sistema.pedidos.entities.Pedido;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class User {
//    @RabbitListener(queues = MessagingConfig.QUEUE)
//    public void mostrar_pedido(Pedido pedido){
//        System.out.println("Pedido registrado: "+pedido);
//    }
}
