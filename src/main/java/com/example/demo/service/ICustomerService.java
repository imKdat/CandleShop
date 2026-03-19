package com.example.demo.service;


import com.example.demo.entity.Customer;

import java.util.List;

interface ICustomerService {
    List<Customer> getCustomers();

    Customer getCustomerById(Long id);

    void createCustomer(Customer customer);

    void updateCustomer(Long id, Customer customer);

    void deleteCustomer(Long id);
}
