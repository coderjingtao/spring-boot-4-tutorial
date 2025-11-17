package com.codeandcry.restapi.posts;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/{version}/posts", version = "v1")
public class PostController {

    @GetMapping
    public List<Post> getAllPosts() {
        return List.of(
                new Post(1L, 1L, "Hello World", "Hello World")
        );
    }

    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Long id) {
        return new Post(1L, 1L, "Hello World", "Hello World");
    }
}
