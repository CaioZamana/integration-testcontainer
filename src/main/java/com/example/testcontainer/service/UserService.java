package com.example.testcontainer.service;

import com.example.testcontainer.exception.EmailJaCadastradoException;
import com.example.testcontainer.model.Customer;
import com.example.testcontainer.repository.CustomerRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final CustomerRepository customerRepository;

    public UserService(CustomerRepository customerRepository1) {
        this.customerRepository = customerRepository1;
    }

    public Optional<Customer> getUserByEmail(String email) {

        return customerRepository.findByEmail(email);

    }

    public Customer createCustomer(String email, String name) {

        Customer customer = new Customer();

        customer.setEmail(email);
        customer.setName(name);

        try {
            return customerRepository.save(customer);
        } catch (DataIntegrityViolationException e) {
            throw new EmailJaCadastradoException("E-mail já existente.");
        }
    }


}
