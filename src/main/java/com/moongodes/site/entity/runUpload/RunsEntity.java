package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Entity
@Table(name = "runs")
public class RunsEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "upload_key")
    private String uploadKey;

    @Column(name = "run_duration")
    private int runDuration;

    @Column(name = "data_time")
    private LocalDateTime dataTime;

    @OneToOne()
    @JoinColumn(name = "character_id")
    private CharacterEntity characterEntity;

    @OneToOne()
    @JoinColumn(name = "npc_id")
    private NpcEntity npcEntity;

    public RunsEntity() {
        this.id = UUID.randomUUID();
        this.dataTime = LocalDateTime.now(ZoneOffset.of("-03:00"));
    }

    public RunsEntity(String uploadKey, int runDuration, CharacterEntity characterEntity, NpcEntity npcEntity) {
        this.id = UUID.randomUUID();;
        this.uploadKey = uploadKey;
        this.runDuration = runDuration;
        this.dataTime = LocalDateTime.now(ZoneOffset.of("-03:00"));
        this.characterEntity = characterEntity;
        this.npcEntity = npcEntity;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUploadKey() {
        return uploadKey;
    }

    public void setUploadKey(String uploadKey) {
        this.uploadKey = uploadKey;
    }

    public int getRunDuration() {
        return runDuration;
    }

    public void setRunDuration(int runDuration) {
        this.runDuration = runDuration;
    }

    public LocalDateTime getDataTime() {
        return dataTime;
    }

    public void setDataTime(LocalDateTime dataTime) {
        this.dataTime = dataTime;
    }

    public CharacterEntity getCharacterEntity() {
        return characterEntity;
    }

    public void setCharacterEntity(CharacterEntity characterEntity) {
        this.characterEntity = characterEntity;
    }

    public NpcEntity getNpcEntity() {
        return npcEntity;
    }

    public void setNpcEntity(NpcEntity npcEntity) {
        this.npcEntity = npcEntity;
    }
}