package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.User;
import com.example.parkingbackend.dto.LoginRequest;
import com.example.parkingbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(LoginRequest request) {
        // 현재 스키마에 비밀번호 컬럼이 없으므로 이메일 존재 여부로만 로그인 처리
        return userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("이메일이 올바르지 않습니다."));
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
    }
}
