package com.rent.rentvideo.controller;

import com.rent.rentvideo.entity.Role;
import com.rent.rentvideo.entity.User;
import com.rent.rentvideo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
       @Autowired
       PasswordEncoder bcryptPasswordEncoder;

       @Autowired
       private UserRepository userRepository;

       @PostMapping("/register")
       public ResponseEntity<User>  registerUser(@RequestBody User user) {
           // Encrypt the password before saving
           if(user.getRole() == null) {
               user.setRole(Role.CUSTOMER); // Default role
           }
           user.setPassword(bcryptPasswordEncoder.encode(user.getPassword()));
           User savedUser = userRepository.save(user);
           System.out.println("Registered User: " + savedUser);
           return ResponseEntity.ok(savedUser);
       }
}
