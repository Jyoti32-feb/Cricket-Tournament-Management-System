package org.example.dao;

import org.example.model.Player;
import org.example.model.Team;
import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TeamDAO {
    public boolean addTeam(Team team){
        try{
            String sql="INSERT INTO team(team_id,team_name,points,net_run_rate) VALUES(?,?,?,?)";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql);
            pst.setInt(1,team.getTeamId());
            pst.setString(2,team.getTeamName());
            pst.setInt(3,team.getPoints());
            pst.setDouble(4,team.getNetRunRate());
            int res=pst.executeUpdate();
            if(res>0){
                return true;
            }


        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public List<Team> getAllTeams(){
        List<Team> teams=new ArrayList<Team>();
        try{
            String sql="SELECT * FROM team";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                Team team=new Team();
                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setPoints(rs.getInt("points"));
                team.setNetRunRate(rs.getDouble("net_run_rate"));
                teams.add(team);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return teams;
    }
    public Team getTeamById(int teamId){
        try{
            String sql="SELECT * FROM team WHERE team_id=?";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            pst.setInt(1,teamId);
            ResultSet rs= pst.executeQuery();
            if(rs.next()){
                Team team=new Team();
                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setPoints(rs.getInt("points"));
                team.setNetRunRate(rs.getDouble("net_run_rate"));
                return team;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public Player getPlayerById(int playerId){
        try{
            String sql="SELECT * FROM player WHERE player_id=?";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            pst.setInt(1,playerId);
            ResultSet rs= pst.executeQuery();
            if(rs.next()){
                Player player=new Player();
                player.setPlayerId(rs.getInt("player_id"));
                player.setTeamId(rs.getInt("team_id"));
                player.setRuns(rs.getInt("runs"));
                player.setBasePrice(rs.getDouble("base_price"));
                player.setWickets(rs.getInt("wickets"));
                player.setPlayerName(rs.getString("player_name"));
                return player;

            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public boolean addPlayer(Player player){
        try{
            String sql="Insert into player(player_id, player_name,runs,wickets ,base_price,team_id) VALUES(?,?,?,?,?,?)";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql);
            pst.setInt(1,player.getPlayerId());
            pst.setString(2,player.getPlayerName());
            pst.setInt(3,player.getRuns());
            pst.setInt(4,player.getWickets());
            pst.setDouble(5,player.getBasePrice());
            if(player.getTeamId() == null){

                pst.setNull(
                        6,
                        java.sql.Types.INTEGER);

            }else{

                pst.setInt(
                        6,
                        player.getTeamId());
            }
            int res=pst.executeUpdate();
            if(res>0){
                return true;
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }
        return false;
    }
    public List<Player> getAllPlayers(){
        List<Player> players=new ArrayList<>();
        try{
            String sql="SELECT * FROM player";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                Player player=new Player();
                player.setPlayerId(rs.getInt("player_id"));
                player.setPlayerName(rs.getString("player_name"));
                player.setRuns(rs.getInt("runs"));
                player.setWickets(rs.getInt("wickets"));
                player.setBasePrice(rs.getDouble("base_price"));
                player.setTeamId(rs.getInt("team_id"));
                players.add(player);

            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }
        return players;
    }
    public boolean auctionPlayer(int playerId,Integer teamId){
        try{
            String sql="UPDATE player  set team_id=? WHERE player_id=?";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            pst.setInt(1,playerId);
            pst.setInt(2,teamId);
            int res=pst.executeUpdate();
            return res>0;
        }catch(Exception e){
            throw new RuntimeException(e);
        }

    }
    public List<Player> getUnsoldPlayers(){
        List<Player> players=new ArrayList<>();
        try{
            String sql="SELECT * FROM player where team_id is NULL";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                Player player=new Player();
                player.setPlayerId(rs.getInt("player_id"));
                player.setPlayerName(rs.getString("player_name"));
                player.setRuns(rs.getInt("runs"));
                player.setWickets(rs.getInt("wickets"));
                player.setBasePrice(rs.getDouble("base_price"));
                player.setTeamId(rs.getInt("team_id"));
                players.add(player);
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return players;
    }
    public List<Player> getPlayersByTeamId(Integer teamId){
        List<Player> players=new ArrayList<>();
        try{
            String sql="SELECT * FROM player where team_id=?";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            pst.setInt(1,teamId);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                Player player=new Player();
                player.setPlayerId(rs.getInt("player_id"));
                player.setPlayerName(rs.getString("player_name"));
                player.setRuns(rs.getInt("runs"));
                player.setWickets(rs.getInt("wickets"));
                player.setBasePrice(rs.getDouble("base_price"));
                player.setTeamId(rs.getInt("team_id"));
                players.add(player);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return players;
    }
    public boolean updatePlayerStats(int playerid, int runs, int wickets)
    {
        try{
            String sql="Update player set runs=runs+? , wickets=wickets+? where player_id=?";
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst= conn.prepareStatement(sql);
            pst.setInt(1,runs);
            pst.setInt(2,wickets);
            pst.setInt(3,playerid);
            int res=pst.executeUpdate();
            return res>0;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
