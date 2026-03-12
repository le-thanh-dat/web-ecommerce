package com.webecommerce.web.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.webecommerce.web.model.User;
import com.webecommerce.web.repository.UserRepository;




@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    // Lấy danh sách tất cả người dùng trong database
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Tìm một người dùng theo ID
    public Optional<User> getUserById(int id) {
        return userRepository.findById(id);
    }
    //kiểm tra trùng tên email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    // Tạo mới một người dùng
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Cập nhật thông tin người dùng theo ID
    public User updateUser(int id, User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setSdt(updatedUser.getSdt());
            user.setAddress(updatedUser.getAddress());
            user.setRole(updatedUser.getRole());
            user.setPassword(updatedUser.getPassword());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found")); // Nếu không tìm thấy, ném lỗi
    }

    // Xoá người dùng theo ID
    public void deleteUser(int id) {
        userRepository.deleteById(id);  
    }
    
    // Hàm xác thực email và password(đăng nhập)
    public Optional<User> authenticateUser(String email, String rawPassword) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(rawPassword, user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
    
    
}
