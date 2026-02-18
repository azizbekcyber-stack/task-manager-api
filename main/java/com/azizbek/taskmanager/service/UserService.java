package com.azizbek.taskmanager.service;

import com.azizbek.taskmanager.domain.User;
import com.azizbek.taskmanager.dto.user.UserCreateRequest;
import com.azizbek.taskmanager.dto.user.UserUpdateRequest;
import com.azizbek.taskmanager.exception.BadRequestException;
import com.azizbek.taskmanager.exception.NotFoundException;
import com.azizbek.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User create(UserCreateRequest req) {
        if (userRepository.existsByPhone(req.getPhone())) {
            throw new BadRequestException("Phone already exists: " + req.getPhone());
        }

        User user = User.builder()
                .fullName(req.getFullName())
                .phone(req.getPhone())
                .build();

        return userRepository.save(user);
    }

    public User get(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));
    }

    public Page<User> list(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User update(UUID id, UserUpdateRequest req) {
        User user = get(id);

        if (!user.getPhone().equals(req.getPhone()) && userRepository.existsByPhone(req.getPhone())) {
            throw new BadRequestException("Phone already exists: " + req.getPhone());
        }

        user.setFullName(req.getFullName());
        user.setPhone(req.getPhone());

        return userRepository.save(user);
    }

    public void delete(UUID id) {
        User user = get(id);
        userRepository.delete(user);
    }
}
