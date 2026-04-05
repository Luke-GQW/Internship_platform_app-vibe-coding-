package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String token;      // JWT token
    private Long userId;       // 用户ID
    private String role;       // 角色：student / teacher / enterprise
}