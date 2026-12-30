package com.example.board.dto.post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostRequest(
        @NotBlank(message = "게시글은 비어 있을 수 없습니다.")
        @Size(min = 1,max = 70,message = "게시글은 1자 이상 70자 이하")
        String content
) {
}
