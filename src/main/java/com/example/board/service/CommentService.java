package com.example.board.service;

import com.example.board.domain.Comment;
import com.example.board.domain.Post;
import com.example.board.dto.comment.CommentRequest;
import com.example.board.dto.comment.CommentResponse;
import com.example.board.repository.CommentRepository;
import com.example.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    //댓글 생성
    public CommentResponse createComment(Long postId, CommentRequest request) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new IllegalArgumentException("게시글이 없습니다."));

        Comment comment = Comment.builder()
                .content(request.content())
                .post(post)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        post.increaseCommentCount();
        Comment saveComment = commentRepository.save(comment);
        return CommentResponse.from(saveComment);
    }

    //댓글 조회
    public List<CommentResponse> getComment(Long postId) {
        return commentRepository.findByPost_PostIdOrderByCreatedAtDesc(postId)
                .stream()
                .map(CommentResponse::from)
                .toList();
    }

    //댓글 수정
    public CommentResponse updateComment(Long postId, Long commentId, CommentRequest request) {
        Comment comment = commentRepository.findByCommentIdAndPost_PostId(commentId, postId)
                .orElseThrow(() -> new IllegalArgumentException("댓글을 찾을 수 없습니다."));

        comment.updateComment(request.content());
        return CommentResponse.from(comment);
    }
    //댓글 삭제
    public void deleteComment(Long postId, Long commentId) {
        Comment comment = commentRepository.findByCommentIdAndPost_PostId(commentId, postId)
                .orElseThrow(() -> new IllegalArgumentException("댓글을 찾을 수 없습니다."));

        Post post = comment.getPost();
        post.decreaseCommentCount();
        commentRepository.delete(comment);

    }
}
