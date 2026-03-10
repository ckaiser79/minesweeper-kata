package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.BoardDimension;
import de.continentale.vu.kata.minesweeper.domain.Cell;
import de.continentale.vu.kata.minesweeper.domain.LandscapeCell;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import de.continentale.vu.kata.minesweeper.domain.SeaCell;

import java.util.stream.Stream;

public class GameBoard {

    private final Cell[][] board;

    public GameBoard(final PlayerBoard playerBoard) {

        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        this.board = new Cell
                [boardDimension.rows()]
                [boardDimension.columns()];

        initBoard(boardDimension, playerBoard);
    }

    private void initBoard(final BoardDimension boardDimension,
                           final PlayerBoard playerBoard) {

        for (int i = 0; i < boardDimension.rows(); i++) {
            for (int j = 0; j < boardDimension.columns(); j++) {

                final var pos = new Position(i, j);
                board[i][j] = playerBoard.isLandscape(pos) ? LandscapeCell.INSTANCE : ClosedSeaCell.INSTANCE;

            }
        }
    }


    public void set(Position position, Cell cell) {
        board[position.row()][position.col()] = cell;
    }

    public Cell get(final Position position) {
        return board[position.row()][position.col()];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("|").append("-".repeat(board.length)).append("|\n");

        Stream.of(board).forEach(row -> {
            sb.append("|");

            Stream.of(row).forEach(col -> {
                switch (col) {
                    case LandscapeCell landscapeCell -> sb.append("L");
                    case ClosedSeaCell closedSeaCell -> sb.append(" ");
                    case MinedCell minedCell -> sb.append("M");
                    case SeaCell seaCell -> sb.append(col.adjacentMines());
                    case null, default -> sb.append("?");
                }

            });
            sb.append("|");
            sb.append("\n");
        });

        sb.append("|").append("-".repeat(board.length)).append("|\n");

        return sb.toString();
    }
}
