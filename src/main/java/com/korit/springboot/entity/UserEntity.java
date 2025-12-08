package com.korit.springboot.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserEntity {
    private int userId;
    private String username;
    private String password;
    private String name;
    private String email;
}

//DB 와 똑같은데 스네이크 -> 카멜표기로 변경해서 그대로 옮겨주기