package com.moongodes.site.repository.runUpload;

import com.moongodes.site.entity.runUpload.NpcEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NpcRepository  extends JpaRepository<NpcEntity, Integer> {
}
