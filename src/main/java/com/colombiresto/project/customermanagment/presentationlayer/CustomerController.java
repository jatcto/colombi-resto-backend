package com.colombiresto.project.customermanagment.presentationlayer;

import com.colombiresto.project.customermanagment.businesslogiclayer.CustomerDataMapper;
import com.colombiresto.project.customermanagment.businesslogiclayer.CustomerService;
import com.colombiresto.project.customermanagment.domainlayer.Customer;
import com.colombiresto.project.customermanagment.presentationlayer.dto.CustomerRequestDTO;
import com.colombiresto.project.customermanagment.presentationlayer.dto.CustomerResponseDTO;
import com.colombiresto.project.customermanagment.presentationlayer.dto.CustomerWithReservationsResponseDTO;
import com.colombiresto.project.reservationmanagment.businesslogiclayer.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerDataMapper mapper;
    private final ReservationService reservationService;

    public CustomerController(CustomerService customerService,
                              CustomerDataMapper mapper,
                              ReservationService reservationService) {
        this.customerService = customerService;
        this.mapper = mapper;
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAll() {
        return ResponseEntity.ok(
                mapper.entityListToResponseDTOList(customerService.getAllCustomers()));
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDTO> getById(@PathVariable UUID customerId) {
        return ResponseEntity.ok(
                mapper.entityToResponseDTO(customerService.getCustomerById(customerId)));
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> create(
            @Valid @RequestBody CustomerRequestDTO request) {
        Customer saved = customerService.createCustomer(mapper.requestDTOToEntity(request));
        URI location = URI.create("/api/v1/customers/" + saved.getCustomerId().getValue());
        return ResponseEntity.created(location).body(mapper.entityToResponseDTO(saved));
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDTO> update(
            @PathVariable UUID customerId,
            @Valid @RequestBody CustomerRequestDTO request) {
        Customer updated = customerService.updateCustomer(
                customerId, mapper.requestDTOToEntity(request));
        return ResponseEntity.ok(mapper.entityToResponseDTO(updated));
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> delete(@PathVariable UUID customerId) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{customerId}/reservations")
    public ResponseEntity<CustomerWithReservationsResponseDTO> getWithReservations(
            @PathVariable UUID customerId) {
        CustomerResponseDTO customer =
                mapper.entityToResponseDTO(customerService.getCustomerById(customerId));

        CustomerWithReservationsResponseDTO dto = new CustomerWithReservationsResponseDTO();
        dto.setCustomerId(customer.getCustomerId());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setDietaryPreferences(customer.getDietaryPreferences());
        dto.setReservationIds(
                reservationService.getReservationsByCustomerId(customerId).stream()
                        .map(r -> r.getReservationId().getValue().toString())
                        .toList());

        return ResponseEntity.ok(dto);
    }
}