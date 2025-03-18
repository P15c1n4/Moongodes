package com.moongodes.site.repository.runUpload;

import com.moongodes.site.entity.runUpload.CharEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CharRepository  extends JpaRepository<CharEntity, UUID> {

}
