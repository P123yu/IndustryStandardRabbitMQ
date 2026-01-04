package com.example.RabbitMQRevise.controller;

import com.example.RabbitMQRevise.dto.StudentDTO;
import com.example.RabbitMQRevise.producer.StudentProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController {

    private final StudentProducer studentProducer;

//    @PostMapping("/publish-message")
//    public void publishMessage(@RequestParam ("message") String message){
//        studentProducer.sendMessage(message);
//    }


    @PostMapping("/publish-message")
    public void publishMessage(@RequestBody StudentDTO studentDTO){
        studentProducer.sendMessage(studentDTO);
    }


}
