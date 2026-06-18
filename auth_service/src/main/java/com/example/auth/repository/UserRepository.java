package com.example.auth.repository;

import com.example.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByMobileNo(String mobileNo);

    Optional<User> findByEmail(String email);

    boolean existsByMobileNo(String mobileNo);

    boolean existsByEmail(String email);
}