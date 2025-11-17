package com.codeandcry.restapi.users;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserController(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @GetMapping(value = "/{version}/users", version = "v1")
    public List<UserDTOv1> findAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDTOV1)
                .toList();
    }

    @GetMapping(value = "/{version}/users", version = "v2")
    public List<UserDTOv2> findAllUsers2() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserDTOV2)
                .toList();
    }

    @GetMapping(value = "/{version}/find-by-email", version = "v1")
    public UserDTOv1 findUserByEmail(@RequestParam String email) {
        User user = userRepository.findByEmail(email);
        if(user == null) {
            throw new RuntimeException("User with email " + email + " not found");
        }
        return userMapper.toUserDTOV1(user);
    }
}
