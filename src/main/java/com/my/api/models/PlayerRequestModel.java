package com.my.api.models;

public class PlayerRequestModel {

    private Integer playerId;

    public PlayerRequestModel() {
    }

    public PlayerRequestModel(Integer playerId) {
        this.playerId = playerId;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public PlayerRequestModel setPlayerId(Integer playerId) {
        this.playerId = playerId;
        return this;
    }
}
