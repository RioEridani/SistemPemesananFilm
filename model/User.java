package model;

import java.util.Date;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String email;
    private String password;
    private List<String> favoriteMovies;
    private List<Booking> bookings;
    private Date memberSince;
    
    // Constructors
    public User() {}
    
    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    // Getters and setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public List<String> getFavoriteMovies() {
        return favoriteMovies;
    }
    
    public void setFavoriteMovies(List<String> favoriteMovies) {
        this.favoriteMovies = favoriteMovies;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
    
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
    
    public Date getMemberSince() {
        return memberSince;
    }
    
    public void setMemberSince(Date memberSince) {
        this.memberSince = memberSince;
    }
}