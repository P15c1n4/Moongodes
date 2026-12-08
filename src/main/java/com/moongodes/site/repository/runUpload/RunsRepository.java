package com.moongodes.site.repository.runUpload;
import com.moongodes.site.entity.runUpload.RunsEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RunsRepository extends JpaRepository<RunsEntity, UUID>{

    @Query(value = "SELECT r.* FROM runs r " +
            "JOIN characters c ON r.character_id = c.id " +
            "JOIN npc n ON r.npc_id = n.id " +
            "JOIN buffs b1 ON c.buffs_id = b1.id " +
            "JOIN buffs b2 ON n.buffs_id = b2.id " +
            "WHERE c.name = :name", nativeQuery = true)
    List<RunsEntity> recoveryRunsByCharacterName(@Param("name") String name, Pageable pageable);

}
