package com.rent.rentvideo.services;

import com.rent.rentvideo.entity.User;
import com.rent.rentvideo.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    public CustomerUserDetailsService(UserRepository userRepository) {
       this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
           User user = userRepository.findByEmail(username)
                   .orElseThrow(()-> new UsernameNotFoundException("User not found with username: " + username));;
           System.out.println("User Role: " + user.getRole());
           return new org.springframework.security.core.userdetails.User(
                   user.getEmail(),
                   user.getPassword(),
                   Collections.singleton(new SimpleGrantedAuthority("ROLE_" +user.getRole()))
           );
    }
}
