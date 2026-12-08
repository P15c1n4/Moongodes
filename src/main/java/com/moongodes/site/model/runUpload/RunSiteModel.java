package com.moongodes.site.model.runUpload;

import java.time.LocalDateTime;
import java.util.UUID;

public class RunSiteModel {
    private UUID id;
    private int run_duration;
    private LocalDateTime data_time;
    private NpcModel npc_statistics;
    private CharacterModel char_statistics;

    public RunSiteModel() {

    }

    public RunSiteModel(UUID id, int run_duration, LocalDateTime data_time, NpcModel npc_statistics, CharacterModel char_statistics) {
        this.id = id;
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

    public NpcModel getNpc_statistics() {
        return npc_statistics;
    }

    public void setNpc_statistics(NpcModel npc_statistics) {
        this.npc_statistics = npc_statistics;
    }

    public CharacterModel getChar_statistics() {
        return char_statistics;
    }

    public void setChar_statistics(CharacterModel char_statistics) {
        this.char_statistics = char_statistics;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
