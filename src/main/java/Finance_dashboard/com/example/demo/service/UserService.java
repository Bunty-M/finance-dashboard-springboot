package Finance_dashboard.com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import Finance_dashboard.com.example.demo.model.User;
import Finance_dashboard.com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
    public boolean isAdmin(User user) {
        return user.getRole().equalsIgnoreCase("ADMIN");
    }
}