package com.colombiresto.project.customermanagment.businesslogiclayer;

import com.colombiresto.project.customermanagment.domainlayer.*;
import com.colombiresto.project.customermanagment.presentationlayer.dto.CustomerRequestDTO;
import com.colombiresto.project.customermanagment.presentationlayer.dto.CustomerResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CustomerDataMapper {

    public CustomerResponseDTO entityToResponseDTO(Customer customer) {
        if (customer == null) return null;

        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setCustomerId(customer.getCustomerId().getValue().toString());
        dto.setFirstName(customer.getFullName().getFirstName());
        dto.setLastName(customer.getFullName().getLastName());
        dto.setEmail(customer.getContactInfo().getEmail());
        dto.setPhone(customer.getContactInfo().getPhone());
        dto.setDietaryPreferences(
                customer.getDietaryPreferences().stream()
                        .map(pref -> pref.getPreference() + " (allergy: " + pref.getAllergy() + ")")
                        .collect(Collectors.toList())
        );
        return dto;
    }

    public List<CustomerResponseDTO> entityListToResponseDTOList(List<Customer> customers) {
        return customers.stream()
                .map(this::entityToResponseDTO)
                .collect(Collectors.toList());
    }

    public Customer requestDTOToEntity(CustomerRequestDTO dto) {
        if (dto == null) return null;

        Name name = new Name(dto.getFirstName(), dto.getLastName());
        ContactInfo contact = new ContactInfo(dto.getEmail(), dto.getPhone());
        Customer customer = new Customer(name, contact);

        if (dto.getDietaryPreferences() != null) {
            dto.getDietaryPreferences().forEach(pref ->
                    customer.addDietaryPreference(new DietaryPreference("none", pref))
            );
        }
        return customer;
    }
}