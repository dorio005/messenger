package ru.fevo.messenger.service;

import ru.fevo.messenger.model.User;
import ru.fevo.messenger.plugin.EmailValidator;
import ru.fevo.messenger.plugin.PasswordHasher;
import ru.fevo.messenger.plugin.PasswordValidator;
import ru.fevo.messenger.plugin.UsernameValidator;
import ru.fevo.messenger.repository.UserRepository;

import java.util.UUID;

public class UserService {
    private User currentUser;
    private final UserRepository usersRepository;

    public UserService(UserRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public void registerUser(String username, String email, String password) {
        if (!UsernameValidator.isValid(username)) {
            throw new RuntimeException("Incorrect username!");
        }

        if (!EmailValidator.isValid(email)) {
            throw new RuntimeException("Incorrect email!");
        }

        if (!PasswordValidator.isValid(password)) {
            throw new RuntimeException("Incorrect password!");
        }

        if (usersRepository.findUserByUsername(username) != null) {
            throw new RuntimeException("User already exists!");
        }
        String passwordHash = PasswordHasher.hash(password);
        User newUser = new User(UUID.randomUUID(), username, email, passwordHash);
        usersRepository.addUser(newUser);
    }

    public void authorizeUser(String username, String password) {
        User user = usersRepository.findUserByUsername(username);

        if (user == null || !user.getPasswordHash().equals(PasswordHasher.hash(password))) {
            throw new RuntimeException("User does not exist!");
        }

        currentUser = user;
    }

    public void logoutCurrentUser() {
        currentUser = null;
    }

    public boolean isUserAuthorized() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}