package service;

import model.Booking;
import org.springframework.stereotype.Service;
import repository.BookingRepository;

import java.util.Optional;

@Service
public class BookingsService {

    private final BookingRepository bookingRepository;

    public BookingsService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

//    public List<Booking> getBookings(){
//        Iterable<T> iterableBooking
//        return null;
//    }

    public Booking getBooking(Integer id){
        Optional<Booking> bookingOptional = bookingRepository.findById(id);
        return bookingOptional.orElse(null);
    }

}
