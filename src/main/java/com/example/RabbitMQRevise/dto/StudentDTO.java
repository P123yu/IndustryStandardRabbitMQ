package com.example.RabbitMQRevise.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class StudentDTO {
    private Integer id;
    private String name;
    private String collegeName;
    private Float marks;
}
