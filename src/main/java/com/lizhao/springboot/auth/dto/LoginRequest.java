package com.lizhao.springboot.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
    @NotBlank(message = "手机号不能为空")
    @Size(min = 5, max = 32, message = "手机号长度不合法")
    String phone,
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 64, message = "密码长度不合法")
    String password) {}

