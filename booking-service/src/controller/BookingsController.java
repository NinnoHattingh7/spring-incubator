package controller;

import entelect.training.incubator.spring.customer.service.CustomersService;
import entelect.training.incubator.spring.flight.service.FlightsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("bookings")

public class BookingsController {

    private CustomersService customersService;
    private FlightsService flightsService;

    @GetMapping("{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Integer id){


        return null;
    }
}
