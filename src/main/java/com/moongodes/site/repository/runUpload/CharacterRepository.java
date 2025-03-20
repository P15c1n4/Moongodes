package com.moongodes.site.repository.runUpload;

import com.moongodes.site.entity.runUpload.CharacterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CharacterRepository extends JpaRepository<CharacterEntity, UUID> {

}
