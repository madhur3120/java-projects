package com.example.app.service;

import com.example.app.exception.UserNotFoundException;
import com.example.app.model.User;
import java.util.*;

public class UserServiceImpl implements UserService {
    private final List<User> userList = new ArrayList<>();
    private final Map<Long, User> userIndex = new HashMap<>();

    @Override
    public void register(User user) {
        userList.add(user);
        userIndex.put(user.getId(), user);
    }

    @Override
    public User getById(Long id) {
        User user = userIndex.get(id);
        if (user == null) {
            throw new UserNotFoundException(id);
        }
        return user;
    }

    @Override
    public List<User> getAll() {
        return new ArrayList<>(userList);
    }
}
