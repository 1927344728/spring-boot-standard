package com.lizhao.springboot.user;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
  Optional<UserEntity> findByIdAndIsDeleted(long id, Integer isDeleted);

  @Query(value = "select * from `user` where phone = :phone and is_deleted = 0 limit 1", nativeQuery = true)
  Optional<UserEntity> findActiveByPhone(@Param("phone") String phone);

  @Query(value = "select * from `user` where token = :token and is_deleted = 0 limit 1", nativeQuery = true)
  Optional<UserEntity> findActiveByToken(@Param("token") String token);
}