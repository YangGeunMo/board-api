package com.example.board.controller;

import com.example.board.dto.comment.CommentRequest;
import com.example.board.dto.comment.CommentResponse;
import com.example.board.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;


    //댓글 생성
    @PostMapping("/api/posts/{postId}/comments")
    public CommentResponse createComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentRequest request
    ) {
        return commentService.createComment(postId, request);
    }

    //댓글 조회
    @GetMapping("/api/posts/{postId}/comments")
    public List<CommentResponse> getComment(
            @PathVariable Long postId
    ) {
        return commentService.getComment(postId);
    }

    //댓글 수정
    @PutMapping("/api/posts/{postId}/comments/{commentId}")
    public CommentResponse updateComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @Valid @RequestBody CommentRequest request
    ) {
        return commentService.updateComment(postId, commentId, request);
    }

    //삭제
    @DeleteMapping("/api/posts/{postId}/comments/{commentId}")
    public void delete(
            @PathVariable Long postId,
            @PathVariable Long commentId
    ) {
        commentService.deleteComment(postId, commentId);

    }
}
