package com.example.usermanager.users;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UserDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    public UserDataSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User("John", "Doe", "555-0101"));
            userRepository.save(new User("Jane", "Smith", "555-0102"));
            userRepository.save(new User("Bob", "Johnson", "555-0103"));
        }
    }
}
