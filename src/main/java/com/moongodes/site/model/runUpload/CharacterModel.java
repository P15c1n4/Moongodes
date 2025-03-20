package com.moongodes.site.model.runUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CharacterModel {
    @JsonProperty("name")
    private String name;
    @JsonProperty("class_id")
    private int class_id;
    @JsonProperty("damage_ps")
    private int damage_ps;
    @JsonProperty("critical_percent")
    private int critical_percent;
    @JsonProperty("damage_total")
    private long damage_total;
    @JsonProperty("damage_percent")
    private int damage_percent;
    @JsonProperty("char_buffs")
    private List<BuffModel> char_buffs;

    public CharacterModel() {
    }

    public CharacterModel(String name, int class_id, int damage_ps, int critical_percent, long damage_total, int damage_percent, List<BuffModel> char_buffs) {
        this.name = name;
        this.class_id = class_id;
        this.damage_ps = damage_ps;
        this.critical_percent = critical_percent;
        this.damage_total = damage_total;
        this.damage_percent = damage_percent;
        this.char_buffs = char_buffs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    public int getDamage_ps() {
        return damage_ps;
    }

    public void setDamage_ps(int damage_ps) {
        this.damage_ps = damage_ps;
    }

    public int getCritical_percent() {
        return critical_percent;
    }

    public long getDamage_total() {
        return damage_total;
    }

    public void setDamage_total(long damage_total) {
        this.damage_total = damage_total;
    }

    public int getDamage_percent() {
        return damage_percent;
    }

    public void setDamage_percent(int damage_percent) {
        this.damage_percent = damage_percent;
    }

    public void setCritical_percent(int critical_percent) {
        this.critical_percent = critical_percent;
    }

    public List<BuffModel> getChar_buffs() {
        return char_buffs;
    }

    public void setChar_buffs(List<BuffModel> char_buffs) {
        this.char_buffs = char_buffs;
    }
}
