package com.example.springbootproject.domain.board.controller;

import com.example.springbootproject.domain.board.dto.BoardRequestDto;
import com.example.springbootproject.domain.board.dto.BoardResponseDto;
import com.example.springbootproject.domain.board.service.BoardService;
import com.example.springbootproject.domain.user.dto.SessionDto;
import com.example.springbootproject.domain.user.entity.UserEntity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    // 의존성 주입 : 필드 주입 , 생성자 주입, setter주입

    @PostMapping("/create")
    public ResponseEntity<BoardResponseDto> create(
            @RequestBody BoardRequestDto requestDto,
            HttpServletRequest httpServletRequest
    ){
        HttpSession session = httpServletRequest.getSession(false);
        if(session == null || session.getAttribute("LOGIN_USER") == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        SessionDto user = (SessionDto) session.getAttribute("LOGIN_USER"); // user객체 가져옴

        return ResponseEntity.ok(boardService.create(requestDto, user.getId()));
    }
}
