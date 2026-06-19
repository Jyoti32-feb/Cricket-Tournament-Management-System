Cricket Tournament Management System
Overview

Cricket Tournament Management System is a console-based Java application built using Maven, JDBC, MySQL, Collections, Streams API, and Layered Architecture.

The application allows users to manage teams, players, player auctions, tournament statistics, and performance rankings.

Technologies Used
Java 17
Maven
JDBC
MySQL
Collections Framework
Streams API
IntelliJ IDEA
Project Architecture
Main
 ↓
Controller
 ↓
Service
 ↓
DAO
 ↓
MySQL Database
Packages
org.example
│
├── controller
├── service
├── dao
├── model
├── util
└── Main.java
Database Tables
Team
Column	Type
team_id	INT
team_name	VARCHAR
points	INT
net_run_rate	DOUBLE
Player
Column	Type
player_id	INT
player_name	VARCHAR
runs	INT
wickets	INT
base_price	DOUBLE
team_id	INT
Features
Team Management
Add Team
View All Teams
Get Team By Id
Player Management
Add Player
View All Players
Get Player By Id
Update Player Statistics
Auction Module
Auction Player To Team
View Unsold Players
View Team Squad
Tournament Analytics
Orange Cap (Highest Run Scorer)
Purple Cap (Highest Wicket Taker)
Top 5 Batsmen
Top 5 Bowlers
Menu Driven Console Application
User-friendly menu
Interactive operations
Continuous execution until exit
Stream API Concepts Used
Max Operation

Orange Cap

players.stream()
       .max(Comparator.comparing(Player::getRuns));

Purple Cap

players.stream()
       .max(Comparator.comparing(Player::getWickets));
Sorting

Top 5 Batsmen

players.stream()
       .sorted(
           Comparator.comparing(Player::getRuns)
                     .reversed())
       .limit(5);

Top 5 Bowlers

players.stream()
       .sorted(
           Comparator.comparing(Player::getWickets)
                     .reversed())
       .limit(5);
Learning Outcomes

This project helped in understanding:

Core Java
Object-Oriented Programming
JDBC CRUD Operations
Maven Project Structure
MySQL Integration
Collections Framework
Streams API
Comparator
Lambda Expressions
Layered Architecture
Exception Handling
Future Enhancements
Points Table
Team Rankings
Match Scheduling
Match Result Management
Net Run Rate Calculation
Team-wise Player Grouping
Spring Boot Migration
REST APIs
React Frontend
Author

Jyoti Pathade
