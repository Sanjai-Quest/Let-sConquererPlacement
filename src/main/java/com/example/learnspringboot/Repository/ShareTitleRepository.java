package com.example.learnspringboot.Repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public class ShareTitleRepository implements ShareRepository {
    @Override
    public void saveShare(String title, String recipient) {
        System.out.println("Note: " + title);
        System.out.println("Shared with: " + recipient);
    }
}
