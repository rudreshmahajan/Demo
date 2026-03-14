package com.example.demo.service;

import com.example.demo.dto.CustomerResponse;
import java.util.List;

public interface CustomerService {

    List<CustomerResponse> getAllCustomers();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse getCustomerByEmail(String email);


    CustomerResponse getCustomerByName(String name);
}
