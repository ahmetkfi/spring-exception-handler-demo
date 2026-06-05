package com.ahmetkfi.exception_handler_demo.service;

import com.ahmetkfi.exception_handler_demo.dto.request.CreateUserRequest;
import com.ahmetkfi.exception_handler_demo.dto.request.UpdateUserRequest;
import com.ahmetkfi.exception_handler_demo.dto.response.UserResponse;
import com.ahmetkfi.exception_handler_demo.exception.UserAlreadyExistsException;
import com.ahmetkfi.exception_handler_demo.exception.UserNotFoundException;
import com.ahmetkfi.exception_handler_demo.model.User;
import com.ahmetkfi.exception_handler_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // Tüm kullanıcıları getir
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.debug("Fetching all users");
        return userRepository.findAll()
                .stream()
                .map(UserResponse::from)
                .toList();
    }

    // ID ile kullanıcı getir → bulamazsa UserNotFoundException
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.debug("Fetching user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserResponse.from(user);
    }

    // Email ile kullanıcı getir → bulamazsa UserNotFoundException
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        log.debug("Fetching user with email: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
        return UserResponse.from(user);
    }

    // Kullanıcı oluştur → email varsa UserAlreadyExistsException
    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        log.debug("Creating user with email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException(request.getEmail());
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .role(request.getRole())
                .build();

        User savedUser = userRepository.save(user);
        log.debug("User created with id: {}", savedUser.getId());

        return UserResponse.from(savedUser);
    }

    // Kullanıcı güncelle → bulamazsa UserNotFoundException
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        log.debug("Updating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }

        return UserResponse.from(user);
    }

    // Kullanıcı sil → bulamazsa UserNotFoundException
    @Transactional
    public void deleteUser(Long id) {
        log.debug("Deleting user with id: {}", id);

        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(id);
        log.debug("User deleted with id: {}", id);
    }
}