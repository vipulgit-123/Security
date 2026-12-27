package org.example.notes.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.notes.models.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);

    Boolean existsByUserName(String username);
}
