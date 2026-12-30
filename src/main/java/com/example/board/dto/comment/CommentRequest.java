package com.example.board.dto.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommentRequest(
        @NotBlank(message = "댓글을 입력해 주세요")
        @Size(min = 1, max = 50, message = "댓글은 1자부터 50이하")
        String content

) {
}
