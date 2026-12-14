package com.colombiresto.project.customermanagment.businesslogiclayer;

import com.colombiresto.project.customermanagment.domainlayer.Customer;
import com.colombiresto.project.customermanagment.repositorylayer.CustomerRepository;
import com.colombiresto.project.exception.ConflictException;
import com.colombiresto.project.exception.ResourceNotFoundException;
import com.colombiresto.project.reservationmanagment.repositorylayer.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ReservationRepository reservationRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository,
                               ReservationRepository reservationRepository) {
        this.customerRepository = customerRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(UUID customerId) {
        return customerRepository.findByCustomerIdValue(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer " + customerId + " not found"));
    }

    @Override
    public Customer createCustomer(Customer customer) {
        if (customerRepository.existsByContactInfoEmail(customer.getContactInfo().getEmail())) {
            throw new ConflictException("Email already registered: " + customer.getContactInfo().getEmail());
        }
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(UUID customerId, Customer updatedCustomer) {
        // Change the existing object so it keeps its database id and CustomerId
        Customer existing = getCustomerById(customerId);
        existing.update(updatedCustomer.getFullName(),
                updatedCustomer.getContactInfo(),
                updatedCustomer.getDietaryPreferences());
        return customerRepository.save(existing);
    }

    @Override
    public void deleteCustomer(UUID customerId) {
        Customer existing = getCustomerById(customerId);
        if (!reservationRepository.findAllByCustomerIdValue(customerId).isEmpty()) {
            throw new ConflictException(
                    "Cannot delete " + existing.getFullName().getFirstName() + " "
                            + existing.getFullName().getLastName()
                            + ": the customer still has reservations. Delete or cancel them first.");
        }
        customerRepository.delete(existing);
    }
}
