package com.acxtech.demoproject;

import com.acxtech.demoproject.entity.Users;
import com.acxtech.demoproject.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataLoader(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin") == null) {
            Users user = new Users();
            user.setUsername("admin");
            user.setPassword("admin");
            userRepository.save(user);
            System.out.println("Preloaded user: admin/admin");
        }
    }
}
