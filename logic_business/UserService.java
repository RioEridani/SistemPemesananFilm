package logic_business;

import model.User;

public interface UserService {
    User getUserById(String id);
    User getUserByEmail(String email);
    User registerUser(String name, String email, String password);
    boolean authenticateUser(String email, String password);
    void addFavoriteMovie(String userId, String movieId);
    void removeFavoriteMovie(String userId, String movieId);

}
