package com.spring.store.repository;

import com.spring.store.model.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}
