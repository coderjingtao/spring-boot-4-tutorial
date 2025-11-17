package com.codeandcry.restapi.users;

public record UserDTOv2(
        Integer id,
        String firstName,
        String lastName,
        String email
) {
}
