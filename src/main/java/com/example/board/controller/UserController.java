package com.example.board.controller;

import com.example.board.domain.User;
import com.example.board.dto.user.UserResponse;
import com.example.board.dto.user.UserSighupRequest;
import com.example.board.repository.UserRepository;
import com.example.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;


    //회원가입
    @PostMapping("/api/v1/users/signup")
    public UserResponse signupUser(@RequestBody UserSighupRequest request) {
        User user = userService.signup(request.username(), request.password());
        return UserResponse.from(user);
    }

}
