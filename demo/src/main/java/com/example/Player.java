package com.example;

public class Player {
    private String name;
    private int wins;

    public Player(String name) {
        this.name = name;
        this.wins = 0;
    }

    public Move makeMove() {
        return Move.getRandomMove();
    }

    public void incrementWins() {
        this.wins++;
    }

    public int getWins() {
        return wins;
    }

    public String getName() {
        return name;
    }

    public void reset() {
        this.wins = 0;
    }
}