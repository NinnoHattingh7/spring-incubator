package controller;

import entelect.training.incubator.spring.customer.service.CustomersService;
import entelect.training.incubator.spring.flight.service.FlightsService;
import model.Booking;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.BookingsService;

@RestController
@RequestMapping("bookings")

public class BookingsController {

   private BookingsService bookingsService;

    @GetMapping("{id}")
    public ResponseEntity<?> getBookingCustomerById(@PathVariable Integer id){
        Booking booking = this.bookingsService.getBooking(id);

        if(booking != null){
            return new ResponseEntity<>(booking, HttpStatus.OK);
        }

        return ResponseEntity.notFound().build();
    }
}
