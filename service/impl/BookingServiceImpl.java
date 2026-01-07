package service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import logic_business.BookingService;
import model.Booking;
import repository.BookingRepository;

public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    
    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    
    @Override
    public List<Booking> getUserBookings(String userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    @Override
    public Booking createBooking(String userId, String movieId, String showtime, List<String> seats, double amount) {
        // Create new booking
        Booking booking = new Booking();
        booking.setId(UUID.randomUUID().toString());
        booking.setUserId(userId);
        booking.setMovieId(movieId);
        booking.setShowtime(showtime);
        booking.setSeats(new ArrayList<>(seats));
        booking.setTotalAmount(amount);
        booking.setBookingDate(new Date());
        booking.setConfirmationCode(generateConfirmationCode());
        
        // Save booking
        bookingRepository.save(booking);
        
        return booking;
    }
    
    @Override
    public String generateConfirmationCode() {
        // Generate a random 8-character confirmation code
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}