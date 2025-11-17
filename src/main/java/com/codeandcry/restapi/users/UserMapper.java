package com.codeandcry.restapi.users;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTOv1 toUserDTOV1(User user) {
        return new UserDTOv1(user.id(), user.name(), user.email());
    }

    public UserDTOv2 toUserDTOV2(User user) {
        String[] names = user.name().split(" ");
        return new UserDTOv2(user.id(), names[0],names[1], user.email());
    }
}
