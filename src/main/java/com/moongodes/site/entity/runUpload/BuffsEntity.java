package com.moongodes.site.entity.runUpload;

import jakarta.persistence.*;

@Entity
@Table(name = "buffs")
public class BuffsEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "buff_list")
    private String buffList;

    public BuffsEntity() {
    }

    public BuffsEntity(String buffList) {
        this.buffList = buffList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBuffList() {
        return buffList;
    }

    public void setBuffList(String buffList) {
        this.buffList = buffList;
    }
}
