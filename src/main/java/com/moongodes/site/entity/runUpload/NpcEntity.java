package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

@Entity
@Table(name = "npc")
public class NpcEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "npc_game_id")
    private int npcGameId;

    @Column(name = "enrage_time")
    private int enrageTime;

    @OneToOne
    @JoinColumn(name = "buffs_id")
    private BuffsEntity buffs;

    public NpcEntity() {
    }

    public NpcEntity(String name, int npcGameId, int enrageTime, BuffsEntity buffs) {
        this.name = name;
        this.npcGameId = npcGameId;
        this.enrageTime = enrageTime;
        this.buffs = buffs;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNpcGameId() {
        return npcGameId;
    }

    public void setNpcGameId(int npcGameId) {
        this.npcGameId = npcGameId;
    }

    public int getEnrageTime() {
        return enrageTime;
    }

    public void setEnrageTime(int enrageTime) {
        this.enrageTime = enrageTime;
    }

    public BuffsEntity getBuffs() {
        return buffs;
    }

    public void setBuffs(BuffsEntity buffs) {
        this.buffs = buffs;
    }
}
