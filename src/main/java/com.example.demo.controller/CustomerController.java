package com.example.demo.controller;

import com.example.demo.dto.CustomerResponse;
import com.example.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/all")
    public List<CustomerResponse> getAllCustomers() {
        System.out.println("Controller: /all called");
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(@PathVariable Long id) {
        System.out.println("Controller: /{id} called with id = " + id);
        return customerService.getCustomerById(id);
    }

    @GetMapping("/email/{email}")
    public CustomerResponse getCustomerByEmail(@PathVariable String email) {
        System.out.println("Controller: /email called with email = " + email);
        return customerService.getCustomerByEmail(email);
    }
    @GetMapping("/email/{email}")
    public CustomerResponse getCustomerByName(@PathVariable String name) {
        System.out.println("Controller: /email called with email = " + name);
        return customerService.getCustomerByName(name);
    }
}
