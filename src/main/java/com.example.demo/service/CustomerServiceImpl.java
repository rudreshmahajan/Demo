package com.example.demo.service;

import com.example.demo.dto.CustomerResponse;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        System.out.println("Service: Fetching all customers from H2 DB");

        List<CustomerEntity> entities = customerRepository.findAll();

        return entities.stream()
                .map(c -> new CustomerResponse(
                        c.getId(),
                        c.getName(),
                        c.getEmail(),
                        c.getMobile()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        System.out.println("Service: Fetching customer by ID = " + id);

        CustomerEntity entity = customerRepository.findById(id).orElse(null);

        if (entity == null) {
            return null;
        }

        return new CustomerResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getMobile()
        );
    }

    @Override
    public CustomerResponse getCustomerByEmail(String email) {
        System.out.println("Service: Fetching customer by Email = " + email);

        CustomerEntity entity = customerRepository.findByEmail(email);

        return new CustomerResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getMobile()
        );
    }

    @Override
    public CustomerResponse getCustomerByName(String name) {
        System.out.println("Service: Fetching customer by Email = " + name);

        CustomerEntity entity = customerRepository.findByName(name);

        return new CustomerResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getMobile()
        );
    }
}
