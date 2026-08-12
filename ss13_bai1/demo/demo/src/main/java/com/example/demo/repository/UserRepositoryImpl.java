package com.example.demo.repository;


import com.example.demo.Model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository //  Đánh dấu này để Spring quản lý làm 1 Bean
public class UserRepositoryImpl implements UserRepository {

    private final List<User> userList = new ArrayList<>();

    public UserRepositoryImpl() {
        // Tạo sẵn 1 User mẫu để test đăng nhập
        // Password mã hóa chữ "123456" bằng BCrypt
        String encodedPassword = new BCryptPasswordEncoder().encode("123456");
        userList.add(new User(1L, "admin", encodedPassword, "ADMIN", true));
        userList.add(new User(2L, "john", encodedPassword, "USER", true));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userList.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }
}
