package com.moongodes.site.repository.runUpload;
import com.moongodes.site.entity.runUpload.RunUploadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RunUploadRepository extends JpaRepository<RunUploadEntity, UUID>{


}
