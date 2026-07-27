package com.interviewace.backend.service;
import java.util.List;
import com.interviewace.backend.entity.User;
import com.interviewace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.interviewace.backend.dto.LoginResponse;
import com.interviewace.backend.jwt.JwtUtil;
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;    
    @Autowired
    private JwtUtil jwtUtil;
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }   
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser != null) {
            existingUser.setFullName(updatedUser.getFullName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            existingUser.setRole(updatedUser.getRole());

            return userRepository.save(existingUser);
    }

    return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
public LoginResponse loginUser(String email, String password) {

    User user = userRepository.findByEmail(email);

    if (user != null && passwordEncoder.matches(password, user.getPassword())) {

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().toString(),
                token
        );
    }

    return null;
}
}