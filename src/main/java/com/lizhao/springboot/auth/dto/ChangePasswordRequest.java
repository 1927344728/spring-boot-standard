package com.lizhao.springboot.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
    @NotBlank(message = "旧密码不能为空")
    @Size(min = 6, max = 64, message = "旧密码长度不合法")
    String oldPassword,
    @NotBlank(message = "新密码不能为空")
    @Size(min = 6, max = 64, message = "新密码长度不合法")
    String newPassword) {}

