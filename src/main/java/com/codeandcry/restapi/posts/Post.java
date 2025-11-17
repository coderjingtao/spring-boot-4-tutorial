package com.codeandcry.restapi.posts;

public record Post(Long id, Long userId, String title, String body) {
}
