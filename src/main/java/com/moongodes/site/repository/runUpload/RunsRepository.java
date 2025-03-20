package com.moongodes.site.repository.runUpload;
import com.moongodes.site.entity.runUpload.RunsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RunsRepository extends JpaRepository<RunsEntity, UUID>{


}
