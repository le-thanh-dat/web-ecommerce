package com.webecommerce.web.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.webecommerce.web.DTO.UserDTO;
import com.webecommerce.web.model.User;
import com.webecommerce.web.repository.UserRepository;
import com.webecommerce.web.services.UserService;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	 @Autowired
	    private UserService userService;
	 
	 @Autowired
	 private PasswordEncoder passwordEncoder;
	 
	 @Autowired
	 private UserRepository userRepository;
	 
	 //đăng ký
	    @PostMapping("/users")
	    public String handleRegisterForm(@ModelAttribute UserDTO userForm, Model model) {
	        if (!userForm.getPassword().equals(userForm.getConfirmPassword())) {
	            model.addAttribute("error", "Mật khẩu xác nhận không khớp");
	            return "signup"; // trả về trang đăng ký nếu có lỗi
	        }
	        //kiểm tra trùng emmail
	        Optional<User> existingUser = userService.getUserByEmail(userForm.getEmail());
	        if (existingUser.isPresent()) {
	            model.addAttribute("error", "Email đã tồn tại. Vui lòng sử dụng email khác.");
	            return "signup";
	        }
	     // Mã hóa mật khẩu người dùng sử dụng BCryptPasswordEncoder
	        String encodedPassword = passwordEncoder.encode(userForm.getPassword());
	        User user = new User();
	        user.setName(userForm.getName());
	        user.setEmail(userForm.getEmail());
	        user.setPassword(encodedPassword);
	        user.setRole("USER");

	        userService.createUser(user);

	        return "redirect:/loginn"; // chuyển sang trang đăng nhập sau khi đăng ký thành công
	    }
	    
	 // trả về trang loginn.html
	    @GetMapping("/loginn")
	    public String showLoginForm() {
	        return "loginn"; 
	    }
	  
	    
	    
	    // đăng nhập 
	    @PostMapping("/loginn")
	    public String handleLogin(@RequestParam String email,
	                              @RequestParam String password,
	                              Model model,
	                              HttpSession session) {

	        Optional<User> userOptional = userService.authenticateUser(email, password);
	        if (userOptional.isPresent()) {
	            User user = userOptional.get();

	            // Lưu user vào session
	            session.setAttribute("currentUser", user);

	            return "redirect:/"; // Đăng nhập thành công → về trang chủ
	        } else {
	            model.addAttribute("error", "Email hoặc mật khẩu không chính xác");
	            return "loginn"; // quay lại trang đăng nhập nếu sai
	        }
	    }

	    
	    //admin
	    @PostConstruct
	    public void createDefaultAdmin() {
	        Optional<User> existingAdmin = userRepository.findByEmail("admin@example.com");
	        if (existingAdmin.isEmpty()) {
	            User admin = new User();
	            admin.setName("Admin");
	            admin.setEmail("admin@example.com");
	            admin.setPassword(passwordEncoder.encode("admin123"));
	            admin.setRole("ADMIN");
	            userRepository.save(admin);
	        }
	    }

}
