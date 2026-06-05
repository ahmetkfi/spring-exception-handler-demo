package com.ahmetkfi.exception_handler_demo.repository;

import com.ahmetkfi.exception_handler_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String username);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByName(String username);

}
