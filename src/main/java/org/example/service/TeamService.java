package org.example.service;

import org.example.dao.TeamDAO;
import org.example.model.Player;
import org.example.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamService {
    TeamDAO teamDAO = new TeamDAO();

    public boolean addTeam(Team team) {
        boolean res=teamDAO.addTeam(team);
        return res;
    }
    public List<Team> getAllTeams() {
        List<Team> teams = teamDAO.getAllTeams();
        return teams;
    }
    public boolean addPlayer(Player player) {
        boolean res=teamDAO.addPlayer(player);
        return res;
    }
    public List<Player> getAllPlayers() {
        List<Player> players = teamDAO.getAllPlayers();
        return players;
    }
    public boolean auctionPlayer(int playerId,Integer teamId) {
        Team team = teamDAO.getTeamById(teamId);
        if(team==null){
            return false;
        }
        Player player=teamDAO.getPlayerById(playerId);
        if(player==null){
            return false;
        }
        if(player.getTeamId()!=null&&player.getTeamId()!=0){
            System.out.println("Player "+playerId+" is already a team");
            return true;
        }
        boolean res=teamDAO.auctionPlayer(playerId,teamId);
        if(res){
            System.out.println("Player "+playerId+" is sold successfully");
            return true;
        }
        else{
            System.out.println("Player "+playerId+" is not sold");
        }
        return false;


    }
    public List<Player> getUnsoldPlayers() {
        List<Player> players = teamDAO.getUnsoldPlayers();
        return players;
    }
    public List<Player> getPlayersByTeamId(Integer teamId) {
        List<Player> players = teamDAO.getPlayersByTeamId(teamId);
        if(players==null){
            return new ArrayList<>();
        }
        return players;
    }
    public boolean updatePlayerStats(int playerId,int runs, int wickets) {
        Player player=teamDAO.getPlayerById(playerId);
        if(player==null){
            System.out.println("Player Not Found");
            return false;
        }
        boolean res=teamDAO.updatePlayerStats(playerId,runs,wickets);
        return res;
    }

    public Player getOrangeCapPlayer(){
        List<Player> players = teamDAO.getAllPlayers();
        return players.stream()
                .max(Comparator.comparing(Player::getRuns))
                .orElse(null);
    }

    public Player getPurpleCapPlayer() {

        List<Player> players = teamDAO.getAllPlayers();

        return players.stream()
                .max(Comparator.comparing(Player::getWickets))
                .orElse(null);
    }
    public List<Player> top5Batsmen() {

        return teamDAO.getAllPlayers()
                .stream().sorted(Comparator.comparing(Player::getRuns)
                                .reversed()).limit(5).toList();
    }
    public List<Player> top5Bowlers() {

        return teamDAO.getAllPlayers()
                .stream().sorted(Comparator
                                .comparing(Player::getWickets)
                                .reversed()).limit(5).toList();
    }
}
