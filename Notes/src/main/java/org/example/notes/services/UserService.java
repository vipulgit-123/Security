package org.example.notes.services;

import org.example.notes.dtos.UserDTO;
import org.example.notes.models.User;

import java.util.List;

public interface UserService {
    void updateUserRole(Long userId, String roleName);

    List<User> getAllUsers();

    UserDTO getUserById(Long id);
}
