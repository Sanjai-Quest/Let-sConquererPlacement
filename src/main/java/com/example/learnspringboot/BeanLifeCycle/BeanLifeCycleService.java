package com.example.learnspringboot.BeanLifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class BeanLifeCycleService {

    BeanLifeCycleService() {
        System.out.println("1. Constructor Called");
    }

    @PostConstruct
    public void intializeBean() {
        System.out.println("2. Bean initialized");
    }

    public void createNote() {
        System.out.println("3. Note Created");
    }

    @PreDestroy
    public void beanDestruction() {
        System.out.println("4. Bean Destroyed");
    }
}
