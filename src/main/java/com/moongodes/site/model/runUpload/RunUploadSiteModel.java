package com.moongodes.site.model.runUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class RunUploadSiteModel {
    private int run_duration;
    private LocalDateTime data_time;
    private NpcStatisticsModel npc_statistics;
    private CharacterStatisticsModel char_statistics;

    public RunUploadSiteModel() {

    }

    public RunUploadSiteModel(int run_duration, LocalDateTime data_time, NpcStatisticsModel npc_statistics, CharacterStatisticsModel char_statistics) {
        this.run_duration = run_duration;
        this.data_time = data_time;
        this.npc_statistics = npc_statistics;
        this.char_statistics = char_statistics;
    }

    public int getRun_duration() {
        return run_duration;
    }

    public void setRun_duration(int run_duration) {
        this.run_duration = run_duration;
    }

    public LocalDateTime getData_time() {

        return data_time;
    }

    public void setData_time(LocalDateTime data_time) {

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
