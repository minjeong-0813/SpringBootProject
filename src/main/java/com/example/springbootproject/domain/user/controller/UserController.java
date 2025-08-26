package com.example.springbootproject.domain.user.controller;

import com.example.springbootproject.domain.user.dto.RequestDto;
import com.example.springbootproject.domain.user.dto.ResponseDto;
import com.example.springbootproject.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDto> register(@RequestBody RequestDto requestDto) {
       // 응답 DTO, 요청 DTO
        return ResponseEntity.ok(userService.register(requestDto));
    }
}
