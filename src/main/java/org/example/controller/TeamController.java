package org.example.controller;

import org.example.model.Player;
import org.example.model.Team;
import org.example.service.TeamService;

import java.util.List;

public class TeamController {
    TeamService teamService = new TeamService();
    public boolean addTeam(Team team){
        ;
        boolean res=teamService.addTeam(team);
        return res;
    }
    public List<Team> getAllTeams(){
        List<Team> teams = teamService.getAllTeams();
        return teams;
    }
    public boolean addPlayer(Player player){
        boolean res=teamService.addPlayer(player);
        return res;
    }
    public List<Player> getAllPlayers(){
        List<Player> players = teamService.getAllPlayers();
        return players;
    }
    public boolean auction(int playerId,Integer teamId){
        boolean res=teamService.auctionPlayer(playerId,teamId);
        return res;
    }

    public List<Player> getUnsoldPlayers(){
        List<Player> players = teamService.getUnsoldPlayers();
        return players;
    }

    public List<Player> getPlayersByTeamId(Integer teamId){
        List<Player> players = teamService.getPlayersByTeamId(teamId);
        return players;
    }
    public boolean updatePlayerStats(int playerid ,int runs, int wickets){
        boolean res=teamService.updatePlayerStats(playerid,runs,wickets);
        return res;
    }
    public Player getOrangeCapPlayer() {
        return teamService.getOrangeCapPlayer();
    }
    public Player getPurpleCapPlayer() {
        return teamService.getPurpleCapPlayer();
    }
    public List<Player> top5Batsmen(){
        return teamService.top5Batsmen();
    }
    public List<Player> top5Bowlers(){
        return teamService.top5Bowlers();
    }
}
