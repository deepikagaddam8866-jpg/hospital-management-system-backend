package com.hospital.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.backend.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
