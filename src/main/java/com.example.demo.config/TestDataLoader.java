package com.example.demo.config;


import com.example.demo.entity.CustomerEntity;
import com.example.demo.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestDataLoader {

    @Bean
    CommandLineRunner loadData(CustomerRepository repo) {
        return args -> {
            repo.save(new CustomerEntity("Rudresh", "rudresh@gmail.com", "9999999999"));
            repo.save(new CustomerEntity("Admin", "admin@gmail.com", "8888888888"));
            repo.save(new CustomerEntity("Tester", "test@gmail.com", "7777777777"));
        };
    }
}
