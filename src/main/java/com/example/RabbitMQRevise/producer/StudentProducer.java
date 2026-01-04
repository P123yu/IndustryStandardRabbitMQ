package com.example.RabbitMQRevise.producer;

import com.example.RabbitMQRevise.dto.StudentDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    private final RabbitTemplate rabbitTemplate;

    public void sendMessage(StudentDTO studentDTO){
        System.out.println(studentDTO+" studentDTO");
        rabbitTemplate.convertAndSend(exchange,routingKey,studentDTO);
    }


}
