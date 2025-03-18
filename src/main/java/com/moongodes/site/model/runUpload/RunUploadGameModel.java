package com.moongodes.site.model.runUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class RunUploadGameModel {
    @JsonProperty("upload_key")
    private String upload_key;

    @JsonProperty("run_duration")
    private int run_duration;

    @JsonProperty("data_time")
    private long data_time;

    @JsonProperty("npc_statistics")
    private NpcStatisticsModel npc_statistics;

    @JsonProperty("char_statistics")
    private CharacterStatisticsModel char_statistics;


    public RunUploadGameModel() {
    }

    public RunUploadGameModel(int run_duration, long data_time, NpcStatisticsModel npc_statistics, CharacterStatisticsModel char_statistics) {
        this.run_duration = run_duration;
        this.data_time = data_time;
        this.npc_statistics = npc_statistics;
        this.char_statistics = char_statistics;
    }

    public String getUpload_key() {
        return upload_key;
    }

    public void setUpload_key(String upload_key) {
        this.upload_key = upload_key;
    }

    public int getRun_duration() {
        return run_duration;
    }

    public void setRun_duration(int run_duration) {
        this.run_duration = run_duration;
    }

    public LocalDateTime getData_time() {
        Instant instant = Instant.ofEpochMilli(data_time);
        return LocalDateTime.ofInstant(instant, ZoneOffset.of("-03:00"));
    }

    public void setData_time(long data_time) {
        this.data_time = data_time;
    }

    public NpcStatisticsModel getNpc_statistics() {
        return npc_statistics;
    }

    public void setNpc_statistics(NpcStatisticsModel npc_statistics) {
        this.npc_statistics = npc_statistics;
    }

    public CharacterStatisticsModel getChar_statistics() {
        return char_statistics;
    }

    public void setChar_statistics(CharacterStatisticsModel char_statistics) {
        this.char_statistics = char_statistics;
    }
}
