package com.example.springbootproject.domain.user.service;

import com.example.springbootproject.domain.user.dto.RequestDto;
import com.example.springbootproject.domain.user.dto.ResponseDto;
import com.example.springbootproject.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ResponseDto register(RequestDto requestDto) {

        userRepository.existsByUsername(requestDto.getUsername());

    }
}
