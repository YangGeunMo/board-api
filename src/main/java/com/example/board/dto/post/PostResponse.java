package com.example.board.dto.post;

import com.example.board.domain.Post;

import java.time.LocalDateTime;

public record PostResponse(
        Long postId,
        String content,
        int commentCount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getPostId(),
                post.getContent(),
                post.getCommentCount(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
