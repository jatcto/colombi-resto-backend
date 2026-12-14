package com.colombiresto.project.customermanagment.businesslogiclayer;

import com.colombiresto.project.customermanagment.domainlayer.Customer;
import java.util.List;
import java.util.UUID;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(UUID customerId);
    Customer createCustomer(Customer customer);
    Customer updateCustomer(UUID customerId, Customer updatedCustomer);
    void deleteCustomer(UUID customerId);
}