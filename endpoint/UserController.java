package endpoint;

import logic_business.UserService;
import model.User;

public class UserController {
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    public User registerUser(String name, String email, String password) {
        return userService.registerUser(name, email, password);
    }
    
    public boolean loginUser(String email, String password) {
        return userService.authenticateUser(email, password);
    }
    
    public User getUserProfile(String userId) {
        return userService.getUserById(userId);
    }
    
    public User getUserByEmail(String email) {
        return userService.getUserByEmail(email);
    }
    
    public void addFavoriteMovie(String userId, String movieId) {
        userService.addFavoriteMovie(userId, movieId);
    }
    
    public void removeFavoriteMovie(String userId, String movieId) {
        userService.removeFavoriteMovie(userId, movieId);
    }
}
