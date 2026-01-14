package com.example;

import java.util.Random;

public enum Move {
    ROCK, 
    PAPER, 
    SCISSORS;

    
    public boolean beats(Move other) {
        return (this == ROCK && other == SCISSORS) ||
               (this == PAPER && other == ROCK) ||
               (this == SCISSORS && other == PAPER);
    }

    
    public static Move getRandomMove() {
        Move[] moves = values();
        Random random = new Random();
        return moves[random.nextInt(moves.length)];
    }
}