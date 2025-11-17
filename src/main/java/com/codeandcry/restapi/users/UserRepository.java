package com.codeandcry.restapi.users;

import jakarta.annotation.Nullable;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {
        users.add(new User(1, "John Liu", "John@gmail.com"));
        users.add(new User(2, "Jane Liu", "Jane@gmail.com"));
        users.add(new User(3, "Joseph Liu", "Joseph@gmail.com"));
        users.add(new User(4, "James Liu", "James@gmail.com"));
    }

    public List<User> findAll() {
        return users;
    }

    @Nullable
    public User findById(Integer id) {
       return users.stream().filter(u -> u.id().equals(id)).findFirst().orElse(null);
    }

    @Nullable public User findByEmail(String email) {
        return users.stream().filter(u -> u.email().equals(email)).findFirst().orElse(null);
    }


}
