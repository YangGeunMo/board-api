package com.example.board.service;

import com.example.board.domain.Post;
import com.example.board.dto.post.PostRequest;
import com.example.board.dto.post.PostResponse;
import com.example.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    //게시글 생성
    public PostResponse createPost(PostRequest request) {

        Post newPost = Post.builder()
                .content(request.content())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Post savePost = postRepository.save(newPost);
        return PostResponse.from(savePost);
    }
}
