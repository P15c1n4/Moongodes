package com.moongodes.site.repository;

import com.moongodes.site.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    UserEntity findByLogin(String userName);

    Optional<UserEntity> findByUploadKey(String uploadKey);
}
