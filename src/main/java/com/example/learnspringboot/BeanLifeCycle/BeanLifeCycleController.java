package com.example.learnspringboot.BeanLifeCycle;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BeanLifeCycleController {

    private final BeanLifeCycleService service;


    BeanLifeCycleController(BeanLifeCycleService service) {
        this.service = service;
    }

    @GetMapping("/note")
    public String beanReturn() {
        service.createNote();
        return "Note created successfully";
    }
}
