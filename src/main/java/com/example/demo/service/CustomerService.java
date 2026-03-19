package com.example.demo.service;

import com.example.demo.entity.Customer;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CustomerService implements ICustomerService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String customerServiceUrl = "http://localhost:8081/api/customer";

    @Override
    public List<Customer> getCustomers() {
        ResponseEntity<List<Customer>> response = restTemplate.exchange(
                customerServiceUrl,
                org.springframework.http.HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Customer>>() {}
        );
        return response.getBody();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return restTemplate.getForObject(customerServiceUrl + "/" + id, Customer.class);
    }

    @Override
    public void createCustomer(Customer customer) {
        restTemplate.postForObject(customerServiceUrl, customer, Customer.class);
    }

    @Override
    public void updateCustomer(Long id, Customer customer) {
        restTemplate.put(customerServiceUrl + "/" + id, customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        restTemplate.delete(customerServiceUrl + "/" + id);
    }
}

