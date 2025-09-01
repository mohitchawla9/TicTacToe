package com.machinecoding.tictactoe.startegies.winningstrategies;

public interface WinningStrategy {
    boolean checkWinner(Board board, Move move);
}
