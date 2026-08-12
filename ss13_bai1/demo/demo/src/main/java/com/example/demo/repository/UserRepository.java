package com.example.demo.repository;

import com.example.demo.Model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
}
