package repository;

import java.util.List;
import model.Booking;

public interface BookingRepository{
    Booking findById(String id);
    List<Booking> findByUserId(String userId);
    void save(Booking booking);
}