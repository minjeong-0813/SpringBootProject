package com.example.springbootproject.domain.user.dto;

import lombok.Getter;

@Getter
public class loginRequestDto {

    private final String username;
    private final String password;

    public loginRequestDto(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
