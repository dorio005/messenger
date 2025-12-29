package ru.fevo.messenger.repository.memory;

import ru.fevo.messenger.model.User;
import ru.fevo.messenger.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        user.setId(UUID.randomUUID());
        users.add(user);
    }

    public void updateUser(User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(user.getId())) {
                users.set(i, user);
                break;
            }
        }
    }

    public void deleteUser(User user) {
        users.removeIf((u) -> u.getId() == user.getId());
    }

    public User findUserById(UUID id) {
        return users.stream().filter((u) -> u.getId().equals(id)).findFirst().orElse(null);
    }

    public User findUserByUsername(String username) {
        return users.stream().filter((u) -> u.getUsername().equals(username)).findFirst().orElse(null);
    }
}
