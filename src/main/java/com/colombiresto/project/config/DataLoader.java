package com.colombiresto.project.config;

import com.colombiresto.project.customermanagment.domainlayer.ContactInfo;
import com.colombiresto.project.customermanagment.domainlayer.Customer;
import com.colombiresto.project.customermanagment.domainlayer.DietaryPreference;
import com.colombiresto.project.customermanagment.domainlayer.Name;
import com.colombiresto.project.customermanagment.repositorylayer.CustomerRepository;
import com.colombiresto.project.reservationmanagment.domainlayer.*;
import com.colombiresto.project.reservationmanagment.repositorylayer.ReservationRepository;
import com.colombiresto.project.restaurantmanagment.domainlayer.*;
import com.colombiresto.project.restaurantmanagment.repositorylayer.RestaurantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Component
public class DataLoader implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final CustomerRepository customerRepository;
    private final ReservationRepository reservationRepository;

    public DataLoader(RestaurantRepository restaurantRepository,
                      CustomerRepository customerRepository,
                      ReservationRepository reservationRepository) {
        this.restaurantRepository = restaurantRepository;
        this.customerRepository = customerRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void run(String... args) {
        if (restaurantRepository.count() > 0) {
            return;
        }
        loadRestaurants();
        loadCustomers();
        loadReservations();
    }

    private void loadRestaurants() {
        String[] names = {"La Arepa Dorada", "El Fogón Paisa", "Sabor Costeño",
                "Casa Cartagena", "El Rincón Valluno", "La Fonda Antioqueña",
                "Brisas de Barranquilla", "El Sazón Boyacense",
                "Café Bogotá", "La Parrilla Llanera"};

        String[][] dishes = {
                {"Arepa de huevo", "Arepa con queso", "Arepa de choclo"},
                {"Bandeja paisa", "Frijoles antioqueños", "Mazamorra"},
                {"Arroz con coco", "Patacones con suero", "Carimañolas"},
                {"Cazuela de mariscos", "Pargo frito", "Posta cartagenera"},
                {"Sancocho de gallina", "Aborrajados", "Champús"},
                {"Calentado paisa", "Chicharrón", "Buñuelos"},
                {"Arroz de lisa", "Butifarra", "Sancocho de guandú"},
                {"Cocido boyacense", "Mazorca asada", "Cuajada con melao"},
                {"Ajiaco santafereño", "Tamal bogotano", "Chocolate santafereño"},
                {"Mamona", "Carne a la llanera", "Tungos"}
        };

        String[] prices = {"14.50", "22.00", "8.00"};

        for (int i = 0; i < names.length; i++) {
            List<OperatingHour> hours = Arrays.stream(DayOfWeek.values())
                    .map(day -> new OperatingHour(day, LocalTime.of(11, 0), LocalTime.of(23, 0)))
                    .toList();

            List<Dish> menu = List.of(
                    dish(dishes[i][0], prices[0]),
                    dish(dishes[i][1], prices[1]),
                    dish(dishes[i][2], prices[2]));

            restaurantRepository.save(Restaurant.reconstitute(
                    new com.colombiresto.project.restaurantmanagment.domainlayer.RestaurantId(id(1, i + 1)),
                    names[i],
                    new Address((100 + i) + " Rue Saint-Denis", "Montreal", "H2X 1K1"),
                    40 + i * 5,
                    hours,
                    menu));
        }
    }

    private Dish dish(String title, String price) {
        return new Dish(title, new Money(new BigDecimal(price), Currency.CAD));
    }

    private void loadCustomers() {
        String[][] people = {
                {"Camila", "Rodríguez"}, {"Santiago", "Gómez"}, {"Valentina", "Martínez"},
                {"Mateo", "López"}, {"Isabella", "García"}, {"Samuel", "Pérez"},
                {"Mariana", "Torres"}, {"Nicolás", "Ramírez"}, {"Daniela", "Vargas"},
                {"Andrés", "Castro"}
        };

        for (int i = 0; i < people.length; i++) {
            Customer customer = new Customer(
                    new com.colombiresto.project.customermanagment.domainlayer.CustomerId(id(2, i + 1)),
                    new Name(people[i][0], people[i][1]),
                    new ContactInfo("customer" + (i + 1) + "@example.com", "450-555-01" + (11 + i)));
            customer.addDietaryPreference(new DietaryPreference("none", "vegetarian"));
            customerRepository.save(customer);
        }
    }

    private void loadReservations() {
        LocalDateTime firstStart = LocalDateTime.of(2027, 1, 1, 18, 0);

        for (int i = 0; i < 50; i++) {
            LocalDateTime start = firstStart.plusDays(i);

            reservationRepository.save(new Reservation(
                    new ReservationId(id(3, i + 1)),
                    new com.colombiresto.project.reservationmanagment.domainlayer.CustomerId(id(2, i % 10 + 1)),
                    new com.colombiresto.project.reservationmanagment.domainlayer.RestaurantId(id(1, i / 5 + 1)),
                    new PartyDetails(i % 6 + 1, "No special notes"),
                    new TimeSlot(start, start.plusHours(2)),
                    ReservationStatus.PENDING));
        }
    }

    private static UUID id(int type, int number) {
        return UUID.fromString(String.format("%d0000000-0000-0000-0000-%012d", type, number));
    }
}