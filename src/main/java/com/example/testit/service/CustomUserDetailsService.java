package com.example.testit.service;

import com.example.testit.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.testit.model.User user = Optional.ofNullable(userRepository.findByUsername(username))
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        String role = user.getRole() == null || user.getRole().isBlank() ? "USER" : user.getRole();
        if (role.startsWith("ROLE_")) {
            role = role.substring("ROLE_".length());
        }

        String password = user.getPassword() == null || user.getPassword().isBlank() ? "password" : user.getPassword();
        if (!password.startsWith("{")) {
            password = "{noop}" + password;
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(password)
                .roles(role)
                .build();
    }
}
