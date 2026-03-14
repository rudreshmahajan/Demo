package com.example.demo.dto;

public class CustomerResponse {

    private Long id;
    private String name;
    private String email;
    private String mobile;

    public CustomerResponse(Long id, String name, String email, String mobile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
}
