package com.machinecoding.tictactoe.startegies.botplayingstrategies;

import com.machinecoding.tictactoe.models.Board;
import com.machinecoding.tictactoe.models.Cell;
import com.machinecoding.tictactoe.models.Move;
import com.machinecoding.tictactoe.models.CellState;

import java.util.List;

public class EasyBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move makeMove(Board board) {
        for (List<Cell> row: board.getBoard()) {
            for (Cell cell: row) {
                if (cell.getCellState().equals(CellState.EMPTY)) {
                    return new Move(
                            cell,
                            null
                    );
                }
            }
        }
        return null;
    }
}
