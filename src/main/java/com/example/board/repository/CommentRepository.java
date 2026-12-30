package com.example.board.repository;

import com.example.board.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    // 특정 게시글의 모든 댓글을 최신순으로 조회
    List<Comment> findByPost_PostIdOrderByCreatedAtDesc(Long postId);

    // 특정 게시글의 특정 댓글 조회
    Optional<Comment> findByCommentIdAndPost_PostId(Long commentId, Long postId);
}
