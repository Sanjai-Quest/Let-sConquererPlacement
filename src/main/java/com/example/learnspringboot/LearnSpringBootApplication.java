package com.example.learnspringboot;

import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnSpringBootApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(LearnSpringBootApplication.class, args);
        BeanLifeCycleService service1 = context.getBean(BeanLifeCycleService.class);
        BeanLifeCycleService service2 = context.getBean(BeanLifeCycleService.class);
        BeanLifeCycleService service3 = new BeanLifeCycleService();
//        service1.createNote();
        System.out.println(service1 == service2);
        System.out.println(service1.equals(service3));

    }

}
