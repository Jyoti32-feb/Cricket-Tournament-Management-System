package org.example.model;

public class Player {
    private int playerId;
    private String playerName;
    private int runs;
    private int wickets;
    private double basePrice;
    private Integer teamId;

    public Player(){

    }
    public Player(int playerId, String playerName, int runs, int wickets, double basePrice,Integer teamId) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.runs = runs;
        this.wickets = wickets;
        this.basePrice = basePrice;
        this.teamId = teamId;

    }
    public int getPlayerId() {
        return playerId;

    }
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public int getRuns() {
        return runs;
    }
    public void setRuns(int runs) {
        this.runs = runs;
    }
    public int getWickets() {
        return wickets;
    }
    public void setWickets(int wickets) {
        this.wickets = wickets;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;

    }
    public Integer getTeamId() {
        return teamId;
    }
    public void setTeamId(Integer teamId) {
        this.teamId = teamId;

    }
    @Override
    public String toString() {
        return getPlayerId()+"  "+getPlayerName()+"  "+getRuns()+"  "+getWickets()+"  "+getBasePrice()+"  "+getTeamId();
    }
}
