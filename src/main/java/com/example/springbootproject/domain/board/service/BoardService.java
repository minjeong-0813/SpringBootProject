package com.example.springbootproject.domain.board.service;

import com.example.springbootproject.domain.board.dto.BoardRequestDto;
import com.example.springbootproject.domain.board.dto.BoardResponseDto;
import com.example.springbootproject.domain.board.entity.Board;
import com.example.springbootproject.domain.board.repository.BoardRepository;
import com.example.springbootproject.domain.user.entity.UserEntity;
import com.example.springbootproject.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;

    public BoardResponseDto create(BoardRequestDto requestDto, Long userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Board board = new Board(requestDto.getTitle(), requestDto.getContent(), user);

        boardRepository.save(board);

        return new BoardResponseDto(
                board.getId(),
                board.getTitle(),
                board.getContent(),
                board.getUser().getUsername()
        );
    }
}
