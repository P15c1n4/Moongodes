package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

@Entity
@Table(name = "npc")
public class NpcEntity {

    @Id
    @Column(name = "npc_id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int npcId;

    @Column(name = "npc_name")
    private String npcName;

    @Column(name = "npc_game_id")
    private int npcGameId;


    public NpcEntity() {
    }

    public NpcEntity( String npcName, int npcGameId) {
        this.npcName = npcName;
        this.npcGameId = npcGameId;
    }

    public int getNpcId() {
        return npcId;
    }

    public void setNpcId(int npcId) {
        this.npcId = npcId;
    }

    public String getNpcName() {
        return npcName;
    }

    public void setNpcName(String npcName) {
        this.npcName = npcName;
    }

    public int getNpcGameId() {
        return npcGameId;
    }

    public void setNpcGameId(int npcGameId) {
        this.npcGameId = npcGameId;
    }
}
