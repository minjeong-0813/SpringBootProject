package com.example.springbootproject.domain.user.service;

import com.example.springbootproject.domain.user.dto.RequestDto;
import com.example.springbootproject.domain.user.dto.ResponseDto;
import com.example.springbootproject.domain.user.dto.loginRequestDto;
import com.example.springbootproject.domain.user.entity.UserEntity;
import com.example.springbootproject.domain.user.entity.UserRole;
import com.example.springbootproject.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // 회원가입 비즈니스 로직
    public ResponseDto register(RequestDto requestDto) {
        //회원 가입
        // userName 아이디 중복검사
        if(userRepository.existsByUsername(requestDto.getUsername())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND); // not_found로 하면 404로 들어옴
        }

        // 패스워드는 인코딩 -> passwordEncoder
        String encryptedPassword= passwordEncoder.encode(requestDto.getPassword());

        // 데이터를 받아와서 저장
        UserEntity userEntity = new UserEntity(
                requestDto.getUsername(),
                encryptedPassword,
                UserRole.forValue(requestDto.getUserRole())
        );

        userRepository.save(userEntity); // save는 객체를 넣어줘야 함.

        return new ResponseDto(
                userEntity.getId(),
                userEntity.getUsername(),
                userEntity.getUserRole()
        );
    }


    public UserEntity login(loginRequestDto requestDto) {
        UserEntity userEntity = userRepository.findByUsername(requestDto.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if(!passwordEncoder.matches(requestDto.getPassword(), userEntity.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        return userEntity;
    }
}
