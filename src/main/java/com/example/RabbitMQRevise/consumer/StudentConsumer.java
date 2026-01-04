package com.example.RabbitMQRevise.consumer;

import com.example.RabbitMQRevise.dto.StudentDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class StudentConsumer {

//    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
//    public void consume(String message){
//        System.out.println(message+" message received to consumer side");
//    }

    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consume(StudentDTO studentDTO){
        System.out.println(studentDTO);
    }
}
