package model;

import java.util.Date;
import java.util.List;

public class Booking {
    private String id;
    private String userId;
    private String movieId;
    private String showtime;
    private List<String> seats;
    private double totalAmount;
    private Date bookingDate;
    private String confirmationCode;
    
    // Constructors
    public Booking() {}
    
    public Booking(String id, String userId, String movieId, String showtime, 
                   List<String> seats, double totalAmount, Date bookingDate, String confirmationCode) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.showtime = showtime;
        this.seats = seats;
        this.totalAmount = totalAmount;
        this.bookingDate = bookingDate;
        this.confirmationCode = confirmationCode;
    }
    
    // Getters and setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getMovieId() {
        return movieId;
    }
    
    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }
    
    public String getShowtime() {
        return showtime;
    }
    
    public void setShowtime(String showtime) {
        this.showtime = showtime;
    }
    
    public List<String> getSeats() {
        return seats;
    }
    
    public void setSeats(List<String> seats) {
        this.seats = seats;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public Date getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
    
    public String getConfirmationCode() {
        return confirmationCode;
    }
    
    public void setConfirmationCode(String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }
}