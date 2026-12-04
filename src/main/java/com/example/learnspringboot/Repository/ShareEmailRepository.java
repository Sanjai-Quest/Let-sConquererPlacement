package com.example.learnspringboot.Repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
public class ShareEmailRepository implements ShareRepository {

    @Override
    public void saveShare(String title, String recipient) {
        System.out.println("Sending via email");
    }

}
