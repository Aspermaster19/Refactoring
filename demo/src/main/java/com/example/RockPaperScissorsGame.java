package com.example;

public class RockPaperScissorsGame {
    private Player p1;
    private Player p2;
    private int roundsPlayed;
    private int draws;
    
    
    private static final int WINS_NEEDED = 3; 

    public RockPaperScissorsGame() {
        this.p1 = new Player("Player 1");
        this.p2 = new Player("Player 2");
        this.roundsPlayed = 0;
        this.draws = 0;
    }

    public void play() {
        System.out.println("--- Inicio del Juego: Piedra, Papel o Tijera ---");
        
        
        while (!isGameOver()) {
            playRound();
        }

        printFinalResult();
    }

    private void playRound() {
        roundsPlayed++;
        System.out.println("\n***** Round: " + roundsPlayed + " *****");

        Move m1 = p1.makeMove();
        Move m2 = p2.makeMove();

        System.out.println(p1.getName() + " eligió: " + m1);
        System.out.println(p2.getName() + " eligió: " + m2);

        determineRoundWinner(m1, m2);
        printScoreBoard();
    }

    private void determineRoundWinner(Move m1, Move m2) {
        if (m1 == m2) {
            draws++;
            System.out.println("Resultado: ¡Empate!");
        } else if (m1.beats(m2)) {
            p1.incrementWins();
            System.out.println("Resultado: Gana " + p1.getName());
        } else {
            p2.incrementWins();
            System.out.println("Resultado: Gana " + p2.getName());
        }
    }

    private boolean isGameOver() {
        
        return p1.getWins() >= WINS_NEEDED || p2.getWins() >= WINS_NEEDED;
    }

    private void printScoreBoard() {
        System.out.println("Marcador -> " + p1.getName() + ": " + p1.getWins() + 
                           " | " + p2.getName() + ": " + p2.getWins() + 
                           " | Empates: " + draws);
    }

    private void printFinalResult() {
        
        System.out.println("       JUEGO TERMINADO       ");
        if (p1.getWins() > p2.getWins()) {
            System.out.println("   GANADOR: " + p1.getName());
        } else {
            System.out.println("   GANADOR: " + p2.getName());
        }
        
    }
}