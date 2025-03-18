package com.moongodes.site.repository.runUpload;

import com.moongodes.site.entity.runUpload.CharBuffsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CharBuffsRepository extends JpaRepository<CharBuffsEntity, UUID> {
}
