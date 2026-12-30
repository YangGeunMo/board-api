package com.example.board.service;

import com.example.board.domain.Post;
import com.example.board.dto.post.PostRequest;
import com.example.board.dto.post.PostResponse;
import com.example.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.List;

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

    //게시글 전체 조회
    public List<PostResponse> findAll() {
        List<PostResponse> findAll = postRepository.findAll()
                .stream()
                .map(PostResponse::from)
                .toList();
        return findAll;

    }

    //게시글 특정 조회
    public PostResponse findById(Long id) {
        Post post = postRepository.findById(id).orElseThrow();
        return PostResponse.from(post);
    }

    //게시글 수정
    public PostResponse updatePost(Long id,PostRequest request) {
        Post post = postRepository.findById(id).orElseThrow();
        post.updatePost(request.content());
        Post savePost = postRepository.save(post);
        return PostResponse.from(savePost);
    }
    //게시글 삭제
    public void deletePost(Long id) {
        Post post = postRepository.findById(id).orElseThrow();
        postRepository.delete(post);
    }
}
