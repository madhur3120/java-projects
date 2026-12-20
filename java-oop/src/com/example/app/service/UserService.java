package com.example.app.service;

import com.example.app.model.User;
import java.util.List;

public interface UserService {
    void register(User user);
    User getById(Long id);
    List<User> getAll();
}
