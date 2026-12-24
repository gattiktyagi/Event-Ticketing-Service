package com.gattik.project.service;

import com.gattik.project.dto.UserRequest;
import com.gattik.project.dto.UserResponse;
import com.gattik.project.entity.User;
import com.gattik.project.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;

    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(u -> new UserResponse(u.getId(),u.getEmail(),u.getRole()));
    }

    public UserResponse getUserById(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);
        return  new UserResponse(user.getId(), user.getEmail(), user.getRole());
    }
    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        if(userRepository.existsByEmail(userRequest.email())){
            throw new IllegalArgumentException("Email already exists");
        }
        User user = new User();
        user.setEmail(userRequest.email());
        user.setPasswordHash(userRequest.password());
        User u=userRepository.save(user);
        return new UserResponse(u.getId(), u.getEmail(), u.getRole());
    }
}
