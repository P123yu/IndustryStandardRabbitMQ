package com.example.RabbitMQRevise.controller;

import com.example.RabbitMQRevise.producer.StudentProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController {

    private final StudentProducer studentProducer;

    @PostMapping("/publish-message")
    public void publishMessage(@RequestParam ("message") String message){
        studentProducer.sendMessage(message);
    }


}
