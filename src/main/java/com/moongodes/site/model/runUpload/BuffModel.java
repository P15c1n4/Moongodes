package com.moongodes.site.model.runUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BuffModel {
    @JsonProperty("id")
    private int id;
    @JsonProperty("time")
    private long time;

    public BuffModel() {
    }

    public BuffModel(int id, long time) {
        this.id = id;
        this.time = time;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }


    @Override
    public String toString(){
        return String.format("{\"id\":%s,\"time\":%s}", getId(), getTime());
    }

}
