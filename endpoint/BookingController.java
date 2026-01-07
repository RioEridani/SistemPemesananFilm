package endpoint;

import java.util.List;

import logic_business.BookingService;
import logic_business.MovieService;
import model.Booking;
import payment_flow.PaymentContext;
import payment_flow.PaymentStrategy;

public class BookingController {
    private final BookingService bookingService;
    private final MovieService movieService;
    private final PaymentContext paymentContext;
    
    public BookingController(BookingService bookingService, MovieService movieService) {
        this.bookingService = bookingService;
        this.movieService = movieService;
        this.paymentContext = new PaymentContext();
    }
    
    public void setPaymentMethod(PaymentStrategy paymentStrategy) {
        paymentContext.setPaymentStrategy(paymentStrategy);
    }
    
    public Booking createBooking(String userId, String movieId, String showtime, 
                               List<String> seats, double amount) {
        try {
            // Process payment
            boolean paymentSuccessful = paymentContext.processPayment(amount);
            
            if (paymentSuccessful) {
                // Create booking
                return bookingService.createBooking(userId, movieId, showtime, seats, amount);
            } else {
                throw new RuntimeException("Payment failed");
            }
        } catch (Exception e) {
            System.err.println("Gagal Membuat Pesanan: " + e.getMessage());
            throw new RuntimeException("Failed to create booking", e);
        }
    }
    
    public List<Booking> getUserBookings(String userId) {
        return bookingService.getUserBookings(userId);
    }
}