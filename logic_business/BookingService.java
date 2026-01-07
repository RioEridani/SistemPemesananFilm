package logic_business;

import java.util.List;

import model.Booking;

public interface BookingService {
    List<Booking> getUserBookings(String userId);
    Booking createBooking(String userId, String movieId, String showtime, List<String> seats, double amount);
    String generateConfirmationCode();
}
