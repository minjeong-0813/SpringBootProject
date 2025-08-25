package com.example.springbootproject.domain.user.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;
    private String password;

    // 권한 부여.. userRole -> user인지 Admin인지
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

}
