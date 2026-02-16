package com.example.testit.adapter.user;

import com.example.testit.model.User;
import com.example.testit.repository.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Primary
public class CurrentUserServiceSecurityContext implements CurrentUserService {

    private final UserRepository userRepository;

    public CurrentUserServiceSecurityContext(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<Long> getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.empty();
        }

        String username = authentication.getName();
        if (username == null || username.isBlank() || "anonymousUser".equals(username)) {
            return Optional.empty();
        }

        User user = userRepository.findByUsername(username);
        return Optional.ofNullable(user).map(User::getId);
    }
}
