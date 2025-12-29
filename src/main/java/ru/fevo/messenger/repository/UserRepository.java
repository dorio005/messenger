package ru.fevo.messenger.repository;

import ru.fevo.messenger.model.User;

import java.util.UUID;

public interface UserRepository {
    void addUser(User user);

    void updateUser(User user);

    void deleteUser(User user);

    User findUserById(UUID id);

    User findUserByUsername(String username);
}
