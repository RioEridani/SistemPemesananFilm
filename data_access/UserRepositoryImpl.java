package data_access;

import java.util.HashMap;
import java.util.Map;

import model.User;
import repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {
    private Map<String, User> users = new HashMap<>();
    
    @Override
    public User findById(String id) {
        return users.get(id);
    }
    
    @Override
    public User findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public void save(User user) {
        users.put(user.getId(), user);
    }
    
    @Override
    public void update(User user) {
        users.put(user.getId(), user);
    }
}
