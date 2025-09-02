package com.example.springbootproject.domain.board.entity;

import com.example.springbootproject.domain.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "boards")
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    public Board(String title, String content, UserEntity user) {
        this.title = title;
        this.content = content;
        this.user = user;
    }

    @Column(nullable = false)
    private String content;

    // 누가 작성했는 지 -> UserEntity 랑 매핑
    // 1:n 관계

    // 연관관계
    @ManyToOne(fetch = FetchType.LAZY)  // jpa연관관계 매핑에서 LAZY : 트랜잭션이
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public Board() {

    }
}
