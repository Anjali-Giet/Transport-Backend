package com.transport.Tranpost.service;

import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Get list of users with the given username
        List<UsersEntity> users = userRepo.getUserByUsername(username);

        // Check if list is empty
        if (users.isEmpty()) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // Take the first user from the list (assuming username is unique)
        UsersEntity user = users.get(0);

        // Build UserDetails object for Spring Security
        return User.withUsername(user.getUsername())
                .password(user.getPassword()) // Use encoded password
                .roles("USER") // roles should be uppercase by convention
                .build();
    }
}
