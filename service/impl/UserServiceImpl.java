package service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import logic_business.UserService;
import model.User;
import repository.UserRepository;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public User getUserById(String id) {
        return userRepository.findById(id);
    }
    
    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    @Override
    public User registerUser(String name, String email, String password) {
        // Check if user already exists
        if (getUserByEmail(email) != null) {
            throw new RuntimeException("User with email " + email + " already exists");
        }
        
        // Create new user
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password); // In real app, this should be hashed
        user.setFavoriteMovies(new ArrayList<>());
        user.setBookings(new ArrayList<>());
        user.setMemberSince(new Date());
        
        // Save user
        userRepository.save(user);
        
        return user;
    }
    
    @Override
    public boolean authenticateUser(String email, String password) {
        User user = getUserByEmail(email);
        return user != null && user.getPassword().equals(password);
    }
    
    @Override
    public void addFavoriteMovie(String userId, String movieId) {
        User user = getUserById(userId);
        if (user != null && !user.getFavoriteMovies().contains(movieId)) {
            user.getFavoriteMovies().add(movieId);
            userRepository.update(user);
        }
    }
    
    @Override
    public void removeFavoriteMovie(String userId, String movieId) {
        User user = getUserById(userId);
        if (user != null) {
            user.getFavoriteMovies().remove(movieId);
            userRepository.update(user);
        }
    }
}