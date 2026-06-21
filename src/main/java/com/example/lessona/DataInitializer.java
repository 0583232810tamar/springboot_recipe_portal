package com.example.lessona;

import com.example.lessona.entity.User;
import com.example.lessona.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            userRepository.save(new User("alice@test.com", "Alice", "123", User.UserRole.USER));
            userRepository.save(new User("bob@test.com", "Bob", "123", User.UserRole.USER));
        }
    }
}