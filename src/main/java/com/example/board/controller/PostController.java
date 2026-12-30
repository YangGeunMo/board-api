package com.example.board.controller;

import com.example.board.dto.post.PostRequest;
import com.example.board.dto.post.PostResponse;
import com.example.board.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    //게시글 생성
    @PostMapping("/api/posts")
    public PostResponse createPost(@RequestBody PostRequest request) {
        return postService.createPost(request);
    }
}
