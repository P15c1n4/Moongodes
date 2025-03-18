package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

@Entity
@Table(name = "npc_buffs")
public class NpcBuffsEntity {

    @Id
    @Column(name = "npc_buff_id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int npcBuffId;
    
    @Column(name = "buffs_list")
    private String buffsList;

    @ManyToOne
    @JoinColumn(name = "npc_id")
    private NpcEntity npcId;


    public NpcBuffsEntity() {
    }

    public NpcBuffsEntity(String buffsList, NpcEntity npcId) {
        this.buffsList = buffsList;
        this.npcId = npcId;
    }

    public int getNpcBuffId() {
        return npcBuffId;
    }

    public void setNpcBuffId(int npcBuffId) {
        this.npcBuffId = npcBuffId;
    }

    public String getBuffsList() {
        return buffsList;
    }

    public void setBuffsList(String buffsList) {
        this.buffsList = buffsList;
    }

    public NpcEntity getNpcId() {
        return npcId;
    }

    public void setNpcId(NpcEntity npcId) {
        this.npcId = npcId;
    }
}
