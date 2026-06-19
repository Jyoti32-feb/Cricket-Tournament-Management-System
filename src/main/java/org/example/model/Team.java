package org.example.model;

public class Team {
    private int teamId;
    private String teamName;
    private int points;
    private double netRunRate;

    public Team(){

    }
    public Team(int teamId, String teamName, int points, double netRunRate) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.points = points;
        this.netRunRate = netRunRate;
    }
    public int getTeamId() {
        return teamId;
    }
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    public String getTeamName() {
        return teamName;
    }
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }
    public double getNetRunRate() {
        return netRunRate;
    }
    public void setNetRunRate(double netRunRate) {
        this.netRunRate = netRunRate;
    }
    @Override
    public String toString() {
        return getTeamId() + " " + getTeamName() + " " + getPoints() + " " + getNetRunRate();
    }


}
