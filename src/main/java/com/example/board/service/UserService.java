package com.example.board.service;

import com.example.board.domain.User;
import com.example.board.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //회원가입
    public User signup(String username, String password) {
        //비밀번호 해시 인코딩
        String encodedPassword = passwordEncoder.encode(password);
        //회원 객체
        User user = User.create(username, encodedPassword);
        // 회원 저장 후 Controller에서 응답 DTO로 변환할 수 있도록 User 엔티티 반환
        return userRepository.save(user);
    }
}
