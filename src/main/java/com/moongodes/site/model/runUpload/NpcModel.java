package com.moongodes.site.model.runUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class NpcModel {
    @JsonProperty("name")
    private String name;
    @JsonProperty("npc_game_id")
    private int npc_game_id;
    @JsonProperty("enrage_time")
    private int enrage_time;
    @JsonProperty("npc_buffs")
    private List<BuffModel> npc_buffs;

    public NpcModel() {
    }

    public NpcModel(String name, int npc_game_id, int enrage_time, List<BuffModel> npc_buffs) {
        this.name = name;
        this.npc_game_id = npc_game_id;
        this.enrage_time = enrage_time;
        this.npc_buffs = npc_buffs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNpc_game_id() {
        return npc_game_id;
    }

    public void setNpc_game_id(int npc_game_id) {
        this.npc_game_id = npc_game_id;
    }

    public int getEnrage_time() {
        return enrage_time;
    }

    public void setEnrage_time(int enrage_time) {
        this.enrage_time = enrage_time;
    }

    public List<BuffModel> getNpc_buffs() {
        return npc_buffs;
    }

    public void setNpc_buffs(List<BuffModel> npc_buffs) {
        this.npc_buffs = npc_buffs;
    }
}
