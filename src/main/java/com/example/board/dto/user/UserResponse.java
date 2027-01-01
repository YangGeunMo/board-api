package com.example.board.dto.user;

import com.example.board.domain.User;

public record UserResponse(
        Long id,
        String username
        //페스워드는 리턴하지 않는다. 이러기 위해 dto를 사용
) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername());
    }
}
