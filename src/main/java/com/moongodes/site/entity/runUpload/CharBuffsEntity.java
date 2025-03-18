package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

@Entity
@Table(name = "char_buffs")
public class CharBuffsEntity {

    @Id
    @Column(name = "char_buff_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int charBuffId;

    @Column(name = "buffs_list")
    private String buffsList;

    @ManyToOne
    @JoinColumn(name = "character_id")
    private CharEntity characterId;

    public CharBuffsEntity() {
    }

    public CharBuffsEntity(String buffsList, CharEntity characterId) {
        this.buffsList = buffsList;
        this.characterId = characterId;
    }

    public int getCharBuffId() {
        return charBuffId;
    }

    public void setCharBuffId(int charBuffId) {
        this.charBuffId = charBuffId;
    }

    public String getBuffsList() {
        return buffsList;
    }

    public void setBuffsList(String buffsList) {
        this.buffsList = buffsList;
    }

    public CharEntity getCharacterId() {
        return characterId;
    }

    public void setCharacterId(CharEntity characterId) {
        this.characterId = characterId;
    }
}
