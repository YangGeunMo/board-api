package com.example.board.controller;

import com.example.board.dto.post.PostRequest;
import com.example.board.dto.post.PostResponse;
import com.example.board.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    //게시글 생성
    @PostMapping("/api/posts")
    public PostResponse createPost(@RequestBody PostRequest request) {
        return postService.createPost(request);
    }

    //게시글 전체 조회
    @GetMapping("/api/posts")
    public List<PostResponse> getPost() {
        return postService.findAll();
    }

    //게시글 특정 조회
    @GetMapping("/api/posts/{id}")
    public PostResponse findId(@PathVariable Long id) {
        return postService.findById(id);
    }

    //게시글 수정
    @PutMapping("/api/posts/{id}")
    public PostResponse updatePost(@PathVariable Long id, @RequestBody PostRequest request) {
        return postService.updatePost(id, request);
    }
    //게시글 삭제
    @DeleteMapping("/api/posts/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.deletePost(id);
    }
}
