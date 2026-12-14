package com.colombiresto.project.restaurantmanagment.presentationlayer;

import com.colombiresto.project.reservationmanagment.businesslogiclayer.ReservationDataMapper;
import com.colombiresto.project.reservationmanagment.businesslogiclayer.ReservationService;
import com.colombiresto.project.restaurantmanagment.businesslogiclayer.RestaurantDataMapper;
import com.colombiresto.project.restaurantmanagment.businesslogiclayer.RestaurantService;
import com.colombiresto.project.restaurantmanagment.domainlayer.Restaurant;
import com.colombiresto.project.restaurantmanagment.presentationlayer.dto.RestaurantRequestDTO;
import com.colombiresto.project.restaurantmanagment.presentationlayer.dto.RestaurantResponseDTO;
import com.colombiresto.project.restaurantmanagment.presentationlayer.dto.RestaurantWithReservationsResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final RestaurantDataMapper mapper;
    private final ReservationService reservationService;
    private final ReservationDataMapper reservationMapper;

    public RestaurantController(RestaurantService restaurantService,
                                RestaurantDataMapper mapper,
                                ReservationService reservationService,
                                ReservationDataMapper reservationMapper) {
        this.restaurantService = restaurantService;
        this.mapper = mapper;
        this.reservationService = reservationService;
        this.reservationMapper = reservationMapper;
    }

    @GetMapping
    public ResponseEntity<List<RestaurantResponseDTO>> getAll() {
        return ResponseEntity.ok(
                mapper.entityListToResponseDTOList(restaurantService.getAllRestaurants()));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<RestaurantResponseDTO> getById(@PathVariable UUID restaurantId) {
        return ResponseEntity.ok(
                mapper.entityToResponseDTO(restaurantService.getRestaurantById(restaurantId)));
    }

    @PostMapping
    public ResponseEntity<RestaurantResponseDTO> create(
            @Valid @RequestBody RestaurantRequestDTO request) {
        Restaurant saved = restaurantService.createRestaurant(mapper.requestDTOToEntity(request));
        URI location = URI.create("/api/v1/restaurants/" + saved.getRestaurantId().getValue());
        return ResponseEntity.created(location).body(mapper.entityToResponseDTO(saved));
    }

    @PutMapping("/{restaurantId}")
    public ResponseEntity<RestaurantResponseDTO> update(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody RestaurantRequestDTO request) {
        Restaurant updated = restaurantService.updateRestaurant(
                restaurantId, mapper.requestDTOToEntity(request));
        return ResponseEntity.ok(mapper.entityToResponseDTO(updated));
    }

    @DeleteMapping("/{restaurantId}")
    public ResponseEntity<Void> delete(@PathVariable UUID restaurantId) {
        restaurantService.deleteRestaurant(restaurantId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{restaurantId}/reservations")
    public ResponseEntity<RestaurantWithReservationsResponseDTO> getWithReservations(
            @PathVariable UUID restaurantId) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);

        return ResponseEntity.ok(new RestaurantWithReservationsResponseDTO(
                mapper.entityToResponseDTO(restaurant),
                reservationMapper.entityListToResponseDTOList(
                        reservationService.getReservationsByRestaurantId(restaurantId))));
    }
}