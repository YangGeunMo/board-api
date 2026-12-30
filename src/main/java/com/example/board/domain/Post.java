package com.example.board.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@SequenceGenerator(name = "post_seq_generator",sequenceName = "post_seq",allocationSize = 50)
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "post_seq_generator")
    private Long postId;

    @NotBlank(message = "내용을 입력해주세요.")
    private String content;

    private int commentCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void updatePost(String content) {
        this.content = content;
    }

    public void increaseCommentCount() {
        commentCount++;
    }

    public void decreaseCommentCount() {
        commentCount--;
    }
}
