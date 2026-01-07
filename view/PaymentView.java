package view;

import java.util.List;

import endpoint.BookingController;
import payment_flow.CreditCardPayment;
import payment_flow.PaymentStrategy;

public class PaymentView implements View {
    private BookingController controller;
    private double amount;
    private String movieTitle;
    private String showtime;
    private List<String> seats;
    
    public PaymentView(BookingController controller) {
        this.controller = controller;
    }
    
    public void setBookingDetails(String movieTitle, String showtime, List<String> seats, double amount) {
        this.movieTitle = movieTitle;
        this.showtime = showtime;
        this.seats = seats;
        this.amount = amount;
    }
    
    public void selectCreditCardPayment(String cardNumber, String cardholderName, 
                                      String expiryMonth, String expiryYear, String cvv) {
        PaymentStrategy strategy = new CreditCardPayment(cardNumber, cardholderName, 
                                                       expiryMonth, expiryYear, cvv);
        controller.setPaymentMethod(strategy);
    }
    
    @Override
    public void render() {
        System.out.println("=== Payment ===");
        System.out.println("Movie: " + movieTitle);
        System.out.println("Showtime: " + showtime);
        System.out.println("Seats: " + String.join(", ", seats));
        System.out.println("Total: Rp" + amount);
    }
    
    @Override
    public void update() {
        // In a real web application, this would update the DOM
        render();
    }
}