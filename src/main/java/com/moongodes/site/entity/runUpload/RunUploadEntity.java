package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "runs")
public class RunUploadEntity {

    @Id
    @Column(name = "run_id")
    private UUID runId;

    @Column(name = "run_duration")
    private int runDuration;

    @Column(name = "data_time")
    private LocalDateTime dataTime;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "character_id")
    private CharEntity characterId;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "char_buff_id")
    private CharBuffsEntity charBuffId;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "npc_id")
    private NpcEntity npcId;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "npc_buff_id")
    private NpcBuffsEntity npcBuffId;

    @Column(name = "enrage_percent")
    private int enragePercent;


    public RunUploadEntity() {
        //FOR MARIADB DATABASE YOU NEED CHECK IF ID EXISTS
        this.runId = UUID.randomUUID();
    }

    public RunUploadEntity(LocalDateTime dataTime, CharEntity characterId, CharBuffsEntity charBuffId, NpcEntity npcId, NpcBuffsEntity npcBuffId, int enragePercent, int runDuration) {
        //FOR MARIADB DATABASE YOU NEED CHECK IF ID EXISTS
        this.runId = UUID.randomUUID();
        this.dataTime = dataTime;
        this.characterId = characterId;
        this.charBuffId = charBuffId;
        this.npcId = npcId;
        this.npcBuffId = npcBuffId;
        this.enragePercent = enragePercent;
        this.runDuration = runDuration;
    }

    public UUID getRunId() {
        return runId;
    }

    public void setRunId(UUID runId) {
        this.runId = runId;
    }

    public LocalDateTime getDataTime() {
        return dataTime;
    }

    public void setDataTime(LocalDateTime dataTime) {
        this.dataTime = dataTime;
    }

    public CharEntity getCharacterId() {
        return characterId;
    }

    public void setCharacterId(CharEntity characterId) {
        this.characterId = characterId;
    }

    public CharBuffsEntity getCharBuffId() {
        return charBuffId;
    }

    public void setCharBuffId(CharBuffsEntity charBuffId) {
        this.charBuffId = charBuffId;
    }

    public NpcEntity getNpcId() {
        return npcId;
    }

    public void setNpcId(NpcEntity npcId) {
        this.npcId = npcId;
    }

    public NpcBuffsEntity getNpcBuffId() {
        return npcBuffId;
    }

    public void setNpcBuffId(NpcBuffsEntity npcBuffId) {
        this.npcBuffId = npcBuffId;
    }

    public int getEnragePercent() {
        return enragePercent;
    }

    public void setEnragePercent(int enragePercent) {
        this.enragePercent = enragePercent;
    }

    public int getRunDuration() {
        return runDuration;
    }

    public void setRunDuration(int runDuration) {
        this.runDuration = runDuration;
    }

}