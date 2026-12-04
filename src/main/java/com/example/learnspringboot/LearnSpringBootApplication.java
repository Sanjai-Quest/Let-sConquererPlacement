package com.example.learnspringboot;

import com.example.learnspringboot.BeanLifeCycle.BeanLifeCycleService;
import com.example.learnspringboot.Service.ShareService;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnSpringBootApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(LearnSpringBootApplication.class, args);
        ShareService service = context.getBean(ShareService.class);
        service.shareNote("Java Collections", "Alex");

    }

}
