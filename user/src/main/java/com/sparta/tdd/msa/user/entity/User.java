package com.sparta.tdd.msa.user.entity;

import com.sparta.tdd.msa.user.entity.enums.UserAuthority;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "p_user")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    private Long id;

    @Column(name = "username", nullable = false, length = 10, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "nickname", nullable = false)
    private String nickname;

    @Enumerated(EnumType.STRING)
    @Column(name = "authority", nullable = false, length = 20)
    private UserAuthority authority;

    @ElementCollection
    @CollectionTable(
        name = "p_user_address",
        joinColumns = @JoinColumn(name = "user_id")
    )
    private List<UserAddress> userAddresses = new ArrayList<>();

    @Builder
    public User(String username, String password, String nickname, UserAuthority authority) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.authority = authority;
        this.userAddresses = new ArrayList<>();
    }
}