package repository;

import model.User;

public interface UserRepository {
    User findById(String id);
    User findByEmail(String email);
    void save(User user);
    void update(User user);
}