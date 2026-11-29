package com.banking.service.Impl;

import com.banking.entity.Customer;
import com.banking.exception.CustomerNotFoundException;
import com.banking.exception.DuplicateEmailException;
import com.banking.repository.CustomerRepository;
import com.banking.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    @Override
    public Customer createCustomer(Customer customer) {

        if(customerRepository.existsByEmail(customer.getEmail()))
        {
            throw new DuplicateEmailException(
                    "Email is already exists: " + customer.getEmail()
            );
        }
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(()->
                new CustomerNotFoundException( "Customer Not found With ID : " + id));
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {

        Customer existingCustomer = customerRepository.findById(id).orElseThrow(()->
                new CustomerNotFoundException( "Customer Not found With ID : " + id));

        if(!existingCustomer.getEmail().equals(customer.getEmail())
                &&  customerRepository.existsByEmail(customer.getEmail()))
        {
            throw new DuplicateEmailException(
                    "Email already exists: " + customer.getEmail()
            );
        }
         existingCustomer.setFirstName(customer.getFirstName());
         existingCustomer.setLastName(customer.getLastName());
         existingCustomer.setEmail(customer.getEmail());
         existingCustomer.setPhone(customer.getPhone());

         return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + id
                        )
                );

        customerRepository.delete(customer);
    }


}
