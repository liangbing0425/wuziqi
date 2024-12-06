package com.whale.nangua.pumpkingobang.bean;

public class ReplayData {
    private int gameId;
    private String endTime;

    public ReplayData(int gameId, String endTime) {
        this.gameId = gameId;
        this.endTime = endTime;
    }

    public int getGameId() {
        return gameId;
    }

    public String getEndTime() {
        return endTime;
    }



}
