package com.codeandcry.restapi.todos;

public record Todo(Long id, Long userId, String title, Boolean completed) {
}
