package fr.fms.spring_mvc.services;

import fr.fms.spring_mvc.dao.UserRepository;
import fr.fms.spring_mvc.model.Role;
import fr.fms.spring_mvc.model.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }

    public boolean register(String username, String password) {

        if (userRepository.existsByUsername(username)) {
            return false;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(Role.USER);

        userRepository.save(user);

        return true;
    }
}
