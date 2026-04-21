package com.lizhao.springboot.user;

import com.lizhao.springboot.common.ApiResponse;
import com.lizhao.springboot.common.MyCustomException;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/user")
@Validated
@Slf4j
public class UserController {
  private final UserRepository userRepository;

  public UserController(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @GetMapping("/{id}")
  public ApiResponse<UserProfileDto> getUserById(@PathVariable @Min(value = 1, message = "id 必须大于 0") long id) {
    log.warn("请求用户信息1: {}", id);
    return userRepository
        .findByIdAndIsDeleted(id, 0)
        .map(UserController::toProfileDto)
        .map(ApiResponse::ok)
        .orElseThrow(() -> new MyCustomException(404, "用户不存在", HttpStatus.NOT_FOUND));
  }

  private static UserProfileDto toProfileDto(UserEntity u) {
    return new UserProfileDto(
      u.getId(),
      u.getUuid(),
      u.getPhone(),
      u.getName(),
      u.getSex(),
      u.getBirthday(),
      u.getAlias(),
      u.getNickname(),
      u.getEmail(),
      u.getRole() == null ? 0 : u.getRole(),
      u.getCreatedAt(),
      u.getUpdatedAt()
    );
  }
}