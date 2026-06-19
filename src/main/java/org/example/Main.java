package org.example;

import org.example.controller.TeamController;
import org.example.model.Player;
import org.example.model.Team;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TeamController teamController = new TeamController();

        int choice;

        do {

            System.out.println("\n========== Cricket Tournament Management ==========");
            System.out.println("1. Add Team");
            System.out.println("2. View All Teams");
            System.out.println("3. Add Player");
            System.out.println("4. View All Players");
            System.out.println("5. Auction Player");
            System.out.println("6. View Unsold Players");
            System.out.println("7. View Team Squad");
            System.out.println("8. Update Player Stats");
            System.out.println("9. Orange Cap");
            System.out.println("10. Purple Cap");
            System.out.println("11. Top 5 Batsmen");
            System.out.println("12. Top 5 Bowlers");
            System.out.println("0. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Team ID : ");
                    int teamId = sc.nextInt();

                    System.out.print("Enter Team Name : ");
                    String teamName = sc.next();

                    System.out.print("Enter Team Points : ");
                    int points = sc.nextInt();

                    System.out.print("Enter Net Run Rate : ");
                    double nrr = sc.nextDouble();

                    Team team =
                            new Team(
                                    teamId,
                                    teamName,
                                    points,
                                    nrr
                            );

                    boolean teamResult =
                            teamController.addTeam(team);

                    if (teamResult) {
                        System.out.println("Team Added Successfully");
                    } else {
                        System.out.println("Team Not Added");
                    }

                    break;

                case 2:

                    List<Team> teams =
                            teamController.getAllTeams();

                    teams.forEach(System.out::println);

                    break;

                case 3:

                    System.out.print("Enter Player ID : ");
                    int playerId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Player Name : ");
                    String playerName = sc.nextLine();

                    System.out.print("Enter Runs : ");
                    int runs = sc.nextInt();

                    System.out.print("Enter Wickets : ");
                    int wickets = sc.nextInt();

                    System.out.print("Enter Base Price : ");
                    double basePrice = sc.nextDouble();

                    System.out.print("Enter Team ID (0 if unsold) : ");
                    int tid = sc.nextInt();

                    Integer playerTeamId =
                            tid == 0 ? null : tid;

                    Player player =
                            new Player(
                                    playerId,
                                    playerName,
                                    runs,
                                    wickets,
                                    basePrice,
                                    playerTeamId
                            );

                    boolean playerResult =
                            teamController.addPlayer(player);

                    if (playerResult) {
                        System.out.println("Player Added");
                    } else {
                        System.out.println("Player Not Added");
                    }

                    break;

                case 4:

                    List<Player> players =
                            teamController.getAllPlayers();

                    players.forEach(System.out::println);

                    break;

                case 5:

                    System.out.print("Enter Player ID : ");
                    int auctionPlayerId =
                            sc.nextInt();

                    System.out.print("Enter Team ID : ");
                    int auctionTeamId =
                            sc.nextInt();

                    boolean auctionResult =
                            teamController.auction(
                                    auctionPlayerId,
                                    auctionTeamId
                            );

                    if (auctionResult) {
                        System.out.println(
                                "Player Auctioned Successfully");
                    } else {
                        System.out.println(
                                "Player Not Auctioned");
                    }

                    break;

                case 6:

                    List<Player> unsoldPlayers =
                            teamController
                                    .getUnsoldPlayers();

                    unsoldPlayers
                            .forEach(System.out::println);

                    break;

                case 7:

                    System.out.print(
                            "Enter Team ID : ");

                    int squadTeamId =
                            sc.nextInt();

                    List<Player> squad =
                            teamController
                                    .getPlayersByTeamId(
                                            squadTeamId);

                    squad.forEach(System.out::println);

                    break;

                case 8:

                    System.out.print(
                            "Enter Player ID : ");

                    int updatePlayerId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Runs To Add : ");

                    int updateRuns =
                            sc.nextInt();

                    System.out.print(
                            "Enter Wickets To Add : ");

                    int updateWickets =
                            sc.nextInt();

                    boolean updateResult =
                            teamController
                                    .updatePlayerStats(
                                            updatePlayerId,
                                            updateRuns,
                                            updateWickets
                                    );

                    if (updateResult) {
                        System.out.println(
                                "Stats Updated");
                    } else {
                        System.out.println(
                                "Stats Not Updated");
                    }

                    break;

                case 9:

                    Player orangeCap =
                            teamController
                                    .getOrangeCapPlayer();

                    if (orangeCap != null) {

                        System.out.println(
                                "===== Orange Cap =====");

                        System.out.println(
                                orangeCap);
                    }

                    break;

                case 10:

                    Player purpleCap =
                            teamController
                                    .getPurpleCapPlayer();

                    if (purpleCap != null) {

                        System.out.println(
                                "===== Purple Cap =====");

                        System.out.println(
                                purpleCap);
                    }

                    break;

                case 11:

                    List<Player> batsmen =
                            teamController
                                    .top5Batsmen();

                    System.out.println(
                            "===== Top 5 Batsmen =====");

                    batsmen
                            .forEach(System.out::println);

                    break;

                case 12:

                    List<Player> bowlers =
                            teamController
                                    .top5Bowlers();

                    System.out.println(
                            "===== Top 5 Bowlers =====");

                    bowlers
                            .forEach(System.out::println);

                    break;

                case 0:

                    System.out.println(
                            "Thank You For Using Cricket Tournament Management System");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 0);

        sc.close();
    }
}