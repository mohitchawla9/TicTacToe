package com.machinecoding.tictactoe.startegies.botplayingstrategies;

import com.machinecoding.tictactoe.models.Board;
import com.machinecoding.tictactoe.models.Move;

public interface BotPlayingStrategy {

    Move makeMove(Board board);
}