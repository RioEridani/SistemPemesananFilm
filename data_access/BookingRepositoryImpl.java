package data_access;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.Booking;
import repository.BookingRepository;

public class BookingRepositoryImpl implements BookingRepository {
    private Map<String, Booking> bookings = new HashMap<>();
    
    @Override
    public Booking findById(String id) {
        return bookings.get(id);
    }
    
    @Override
    public List<Booking> findByUserId(String userId) {
        return bookings.values().stream()
                .filter(booking -> booking.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
    
    @Override
    public void save(Booking booking) {
        bookings.put(booking.getId(), booking);
    }
}

