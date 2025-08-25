package com.example.springbootproject.domain.user.dto;

import com.example.springbootproject.domain.user.entity.UserRole;
import lombok.Getter;

@Getter
public class ResponseDto {
    private final Long id;
    private final String username;
    private final UserRole userRole;

    public ResponseDto(Long id, String username, UserRole userRole) {
        this.id = id;
        this.username = username;
        this.userRole = userRole;
    }
}
