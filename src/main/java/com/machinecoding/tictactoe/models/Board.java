package com.machinecoding.tictactoe.models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int size;
    private List<List<Cell>> board;
    public Board(int dimension) {
        size = dimension;
        board = new ArrayList<>(); // []

        for (int i = 0; i < dimension; ++i) { // [[], [], []]
            board.add(new ArrayList<>());

            for (int j = 0; j < dimension; ++j) { // [[o o o] [o o o] [o o o]]
                board.get(i).add(new Cell(i, j));
            }
        }

    }

    public List<Cell>[] getBoard() {
    }
}
