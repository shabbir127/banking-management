package com.banking.service;

import com.banking.entity.Customer;

import java.util.List;

public interface CustomerService {

    //saving the customer records.
    Customer createCustomer(Customer customer);

    //getting all customer records At once.
    List<Customer> getAllCustomers();

    //getting customer by id
    Customer getCustomerById(Long id);

    //update customer by id
    Customer updateCustomer(Long id, Customer customer);

    //delete customer by Id
    void deleteCustomer(Long id);



}
