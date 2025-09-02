package com.example.springbootproject.domain.user.controller;

import com.example.springbootproject.domain.user.dto.RequestDto;
import com.example.springbootproject.domain.user.dto.ResponseDto;
import com.example.springbootproject.domain.user.dto.SessionDto;
import com.example.springbootproject.domain.user.dto.loginRequestDto;
import com.example.springbootproject.domain.user.entity.UserEntity;
import com.example.springbootproject.domain.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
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

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody loginRequestDto requestDto, HttpServletRequest httpServletRequest) {
        // 아이디 비밀번호를 입력 받기
        UserEntity user = userService.login(requestDto);

        // true : 세션이 있으면 그 세션을 가져오고 없으면 새로 만듬
        // false : 세션이ㅣ 있으면 가져오지만 없으면 null로 반환
        HttpSession session = httpServletRequest.getSession(true);

        SessionDto s = new SessionDto(user.getId(), user.getUsername(), user.getUserRole());

        session.setAttribute("LOGIN_USER", s);       // LOGIN_USER s
        session.setMaxInactiveInterval(30 * 60);        // 세션 유지 시간

        //세션에 저장을 할거야 -> 서버에 저장
        return ResponseEntity.ok("Login_ok");
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest httpServletRequest) {
        HttpSession session = httpServletRequest.getSession(false);
        if(session != null){
            session.invalidate(); // 세션을 무효화시킴 -> 로그아웃
        }
        return ResponseEntity.ok("Logout ok");
    }
}
