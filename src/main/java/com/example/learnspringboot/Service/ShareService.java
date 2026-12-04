package com.example.learnspringboot.Service;

import com.example.learnspringboot.Repository.ShareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShareService {

    private final ShareRepository repo;
    @Autowired
    public ShareService(ShareRepository repo) {
        this.repo = repo;
    }

    public void shareNote(String title, String recipient) {
        repo.saveShare(title, recipient);
        System.out.println("Note shared successfully!");
    }

}
