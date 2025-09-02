package com.example.springbootproject.domain.board.dto;

import jakarta.persistence.Column;
import lombok.Getter;

@Getter
public class BoardRequestDto {

    private final String title;
    private final String content;

    public BoardRequestDto(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
