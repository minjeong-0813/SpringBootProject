package com.example.springbootproject.domain.user.dto;

import lombok.Getter;

@Getter
public class RequestDto {
    private final String username;
    private final String password;
    private final String userRole;

    public RequestDto(String username, String password, String userRole) {
        this.username = username;
        this.password = password;
        this.userRole = userRole;
    }
}
